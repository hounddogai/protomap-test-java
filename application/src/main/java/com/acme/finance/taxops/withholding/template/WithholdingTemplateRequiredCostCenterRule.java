package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record WithholdingTemplateRequiredCostCenterRule(String message) implements WithholdingTemplateRule {
    @Override
    public List<String> check(WithholdingTemplate item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
