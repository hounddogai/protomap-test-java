package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public final class AttestationScheduleRules {
    private AttestationScheduleRules() {}

    public static AttestationScheduleValidator defaultAttestationScheduleValidator() {
        return new AttestationScheduleValidator(
                new ArrayList<>(List.of(
                        new AttestationScheduleWindowDaysRangeRule(64, 80),
                        new AttestationScheduleRequiredCodeRule("attestation schedule needs this field"),
                        new AttestationScheduleLabelLengthRule(255),
                        new AttestationScheduleAllowedLabelRule(new ArrayList<>(List.of("seasonal"))),
                        new AttestationScheduleValueDateRangeRule(80, 1000))));
    }
}
