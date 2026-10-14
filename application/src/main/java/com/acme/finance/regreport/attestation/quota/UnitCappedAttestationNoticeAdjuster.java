package com.acme.finance.regreport.attestation.quota;

import java.util.Map;

public record UnitCappedAttestationNoticeAdjuster(
        Map<String, Double> factors) implements CappedAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(CappedAttestationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
