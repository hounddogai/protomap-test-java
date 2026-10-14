package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public final class AttestationReservationRules {
    private AttestationReservationRules() {}

    public static AttestationReservationValidator defaultAttestationReservationValidator() {
        return new AttestationReservationValidator(
                new ArrayList<>(List.of(
                        new AttestationReservationSequenceRangeRule(64, 86400),
                        new AttestationReservationAllowedGlAccountRule(new ArrayList<>()),
                        new AttestationReservationRequiredTitleRule("attestation reservation needs this field"),
                        new AttestationReservationRequiredCodeRule("attestation reservation needs a value"))));
    }
}
