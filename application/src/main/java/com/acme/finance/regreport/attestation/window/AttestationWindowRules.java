package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public final class AttestationWindowRules {
    private AttestationWindowRules() {}

    public static AttestationWindowValidator defaultAttestationWindowValidator() {
        return new AttestationWindowValidator(
                new ArrayList<>(List.of(
                        new AttestationWindowRateRangeRule(2.4, 226.4),
                        new AttestationWindowAllowedTitleRule(new ArrayList<>()),
                        new AttestationWindowLocaleLengthRule(80),
                        new AttestationWindowRequiredCodeRule("attestation window needs a value"))));
    }
}
