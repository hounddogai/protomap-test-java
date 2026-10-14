package com.acme.finance.regreport.attestation.group;

import java.util.Map;

public record NameStrictAttestationNoticeAdjuster(
        Map<String, Double> factors) implements StrictAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictAttestationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
