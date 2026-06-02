# Phan tich: @Secured vs @PreAuthorize

## @Secured la gi

@Secured chi cho phep kiem tra xem nguoi dung co thuoc mot role cu the hay khong.
Vi du: @Secured("ROLE_PO") - chi cho phep nguoi co role PO vao phuong thuc nay.
No khong the truy cap vao cac tham so cua phuong thuc hay ket qua tra ve.

## @PreAuthorize la gi

@PreAuthorize su dung Spring Expression Language (SpEL) nen co the viet dieu kien phuc tap hon.
Vi du: @PreAuthorize("hasRole('PO') and @taskService.isTaskOwner(#taskId, principal.username)")
No co the doc tham so cua phuong thuc (dung #tenThamSo), goi bean trong Spring context (dung @tenBean.method()),
va ket hop nhieu dieu kien voi and, or, not.

## Nen chon cai nao cho yeu cau "chi nguoi tao task moi duoc xoa"

Nen chon @PreAuthorize.

Li do: yeu cau nay can kiem tra xem nguoi dang dang nhap co phai la nguoi tao ra task do hay khong.
Thong tin nay nam trong co so du lieu, khong phai chi la role.
Vi vay can phai goi mot service method de lay thong tin do va so sanh voi nguoi dung hien tai.
@Secured khong the lam duoc dieu nay vi no chi kiem tra role don gian.
@PreAuthorize lam duoc vi no ho tro goi @taskService.isTaskOwner(#taskId, principal.username) truc tiep trong annotation.
