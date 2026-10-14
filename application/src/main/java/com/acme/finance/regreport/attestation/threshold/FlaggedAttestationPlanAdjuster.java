package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
