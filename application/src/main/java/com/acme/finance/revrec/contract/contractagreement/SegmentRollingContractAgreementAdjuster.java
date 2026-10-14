package com.acme.finance.revrec.contract.contractagreement;

import java.util.Map;

public record SegmentRollingContractAgreementAdjuster(
        Map<String, Double> factors) implements RollingContractAgreementModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(RollingContractAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
