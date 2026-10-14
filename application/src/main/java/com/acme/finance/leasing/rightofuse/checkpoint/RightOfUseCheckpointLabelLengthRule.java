package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseCheckpointLabelLengthRule(int maxLength) implements RightOfUseCheckpointRule {
    @Override
    public List<String> check(RightOfUseCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
