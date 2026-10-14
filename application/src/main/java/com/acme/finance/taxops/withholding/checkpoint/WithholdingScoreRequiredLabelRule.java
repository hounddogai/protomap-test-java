package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScoreRequiredLabelRule(String message) implements WithholdingScoreRule {
    @Override
    public List<String> check(WithholdingScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
