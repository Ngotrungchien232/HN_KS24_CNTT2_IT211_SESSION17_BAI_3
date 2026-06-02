package com.session17_bai3;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;

@Service("taskService")
public class TaskService {

    // Du lieu gia lap: taskId -> username nguoi tao
    private final Map<UUID, String> taskCreatorMap = Map.of(
        UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), "dev1",
        UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"), "qa1"
    );

    // Du lieu gia lap: taskId -> username nguoi so huu (DEV hoac QA)
    private final Map<UUID, String> taskOwnerMap = Map.of(
        UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), "dev1",
        UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"), "qa1"
    );

    public boolean isTaskOwner(UUID taskId, String username) {
        String owner = taskOwnerMap.get(taskId);
        return username != null && username.equals(owner);
    }

    public String getTaskCreator(UUID taskId) {
        return taskCreatorMap.getOrDefault(taskId, "");
    }
}
