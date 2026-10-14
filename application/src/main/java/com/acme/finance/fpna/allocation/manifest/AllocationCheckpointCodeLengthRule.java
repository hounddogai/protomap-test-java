package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record AllocationCheckpointCodeLengthRule(int maxLength) implements AllocationCheckpointRule {
    @Override
    public List<String> check(AllocationCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
