package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyAttestationPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
