package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.Map;

public record CategoryLenientBankStatementTemplateAdjuster(
        Map<String, Double> factors) implements LenientBankStatementTemplateFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LenientBankStatementTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
