package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationSummaryRequiredLabelRule(String message) implements ValidationSummaryRule {
    @Override
    public List<String> check(ValidationSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
