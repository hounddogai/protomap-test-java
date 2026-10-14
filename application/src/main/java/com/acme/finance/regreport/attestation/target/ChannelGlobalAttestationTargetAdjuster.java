package com.acme.finance.regreport.attestation.target;

import java.util.Map;

public record ChannelGlobalAttestationTargetAdjuster(
        Map<String, Double> factors) implements GlobalAttestationTargetAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(GlobalAttestationTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
