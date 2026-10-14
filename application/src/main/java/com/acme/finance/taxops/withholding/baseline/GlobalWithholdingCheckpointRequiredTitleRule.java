package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingCheckpointRequiredTitleRule(String message) implements GlobalWithholdingCheckpointRule {
    @Override
    public List<String> check(GlobalWithholdingCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
