package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public record ValidationCheckpointRequiredLabelRule(String message) implements ValidationCheckpointRule {
    @Override
    public List<String> check(ValidationCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
