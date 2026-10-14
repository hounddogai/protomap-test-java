package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record WithholdingTemplateCostCenterLengthRule(int maxLength) implements WithholdingTemplateRule {
    @Override
    public List<String> check(WithholdingTemplate item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
