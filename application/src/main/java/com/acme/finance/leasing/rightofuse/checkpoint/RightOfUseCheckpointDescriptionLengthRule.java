package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseCheckpointDescriptionLengthRule(int maxLength) implements RightOfUseCheckpointRule {
    @Override
    public List<String> check(RightOfUseCheckpoint item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
