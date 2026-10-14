package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public final class AttestationSlotRules {
    private AttestationSlotRules() {}

    public static AttestationSlotValidator defaultAttestationSlotValidator() {
        return new AttestationSlotValidator(
                new ArrayList<>(List.of(
                        new AttestationSlotAllowedCodeRule(new ArrayList<>(List.of("manual", "primary"))),
                        new AttestationSlotCodeLengthRule(86400),
                        new AttestationSlotRequiredNotesRule("attestation slot needs an entry"),
                        new AttestationSlotLimitRangeRule(32, 64),
                        new AttestationSlotRequiredNameRule("attestation slot needs an entry"))));
    }
}
