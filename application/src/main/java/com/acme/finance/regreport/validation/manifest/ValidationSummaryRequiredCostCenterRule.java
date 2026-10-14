package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationSummaryRequiredCostCenterRule(String message) implements ValidationSummaryRule {
    @Override
    public List<String> check(ValidationSummary item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
