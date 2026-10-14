package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public record CollateralAssignmentRequiredSummaryRule(String message) implements CollateralAssignmentRule {
    @Override
    public List<String> check(CollateralAssignment item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
