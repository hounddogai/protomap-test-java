package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ExposureSummaryRequiredLabelRule(String message) implements ExposureSummaryRule {
    @Override
    public List<String> check(ExposureSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
