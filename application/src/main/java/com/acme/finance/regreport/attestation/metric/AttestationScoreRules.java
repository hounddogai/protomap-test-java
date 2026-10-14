package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public final class AttestationScoreRules {
    private AttestationScoreRules() {}

    public static AttestationScoreValidator defaultAttestationScoreValidator() {
        return new AttestationScoreValidator(
                new ArrayList<>(List.of(
                        new AttestationScoreRequiredTitleRule("attestation score needs an entry"),
                        new AttestationScoreTitleLengthRule(255),
                        new AttestationScoreWeightRangeRule(0.0, 1330.4),
                        new AttestationScoreContactEmailLengthRule(80),
                        new AttestationScoreUpdatedAtRangeRule(16, 1000),
                        new AttestationScorePhoneLengthRule(255))));
    }
}
