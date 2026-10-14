package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseCheckpointRequiredLabelRule(String message) implements RightOfUseCheckpointRule {
    @Override
    public List<String> check(RightOfUseCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
