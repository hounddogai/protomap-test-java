package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingCheckpointRequiredNameRule(String message) implements WithholdingCheckpointRule {
    @Override
    public List<String> check(WithholdingCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
