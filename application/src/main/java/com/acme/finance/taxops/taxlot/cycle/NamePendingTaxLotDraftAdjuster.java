package com.acme.finance.taxops.taxlot.cycle;

import java.util.Map;

public record NamePendingTaxLotDraftAdjuster(Map<String, Double> factors) implements PendingTaxLotDraftStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingTaxLotDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
