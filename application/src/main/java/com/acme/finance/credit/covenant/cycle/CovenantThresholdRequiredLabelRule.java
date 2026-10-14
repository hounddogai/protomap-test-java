package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantThresholdRequiredLabelRule(String message) implements CovenantThresholdRule {
    @Override
    public List<String> check(CovenantThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
