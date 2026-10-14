package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyAttestationClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
