package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateSummaryRequiredCostCenterRule(String message) implements TemplateSummaryRule {
    @Override
    public List<String> check(TemplateSummary item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
