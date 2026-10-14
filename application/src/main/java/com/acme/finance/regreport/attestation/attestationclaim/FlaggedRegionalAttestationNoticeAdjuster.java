package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalAttestationNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
