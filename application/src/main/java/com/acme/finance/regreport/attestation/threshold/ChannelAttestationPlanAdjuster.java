package com.acme.finance.regreport.attestation.threshold;

import java.util.Map;

public record ChannelAttestationPlanAdjuster(Map<String, Double> factors) implements AttestationPlanAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(AttestationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
