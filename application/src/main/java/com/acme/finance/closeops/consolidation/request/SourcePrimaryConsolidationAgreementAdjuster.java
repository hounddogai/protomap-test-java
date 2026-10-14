package com.acme.finance.closeops.consolidation.request;

import java.util.Map;

public record SourcePrimaryConsolidationAgreementAdjuster(
        Map<String, Double> factors) implements PrimaryConsolidationAgreementStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PrimaryConsolidationAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
