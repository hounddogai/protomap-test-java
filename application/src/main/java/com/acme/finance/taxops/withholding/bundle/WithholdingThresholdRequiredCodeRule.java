package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingThresholdRequiredCodeRule(String message) implements WithholdingThresholdRule {
    @Override
    public List<String> check(WithholdingThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
