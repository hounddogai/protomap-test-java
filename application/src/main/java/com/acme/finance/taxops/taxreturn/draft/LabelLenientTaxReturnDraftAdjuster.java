package com.acme.finance.taxops.taxreturn.draft;

import java.util.Map;

public record LabelLenientTaxReturnDraftAdjuster(Map<String, Double> factors) implements LenientTaxReturnDraftAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientTaxReturnDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
