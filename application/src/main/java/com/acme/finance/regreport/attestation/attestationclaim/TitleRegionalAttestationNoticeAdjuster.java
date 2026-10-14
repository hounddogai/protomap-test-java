package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.Map;

public record TitleRegionalAttestationNoticeAdjuster(
        Map<String, Double> factors) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
