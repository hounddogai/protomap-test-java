package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationSnapshotRequiredCostCenterRule(
        String message) implements FallbackValidationSnapshotRule {
    @Override
    public List<String> check(FallbackValidationSnapshot item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
