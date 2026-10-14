package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
