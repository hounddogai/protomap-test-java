package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
