package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBatchRequiredLabelRule(String message) implements WithholdingBatchRule {
    @Override
    public List<String> check(WithholdingBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
