package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public record RenewalCheckpointRequiredLabelRule(String message) implements RenewalCheckpointRule {
    @Override
    public List<String> check(RenewalCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
