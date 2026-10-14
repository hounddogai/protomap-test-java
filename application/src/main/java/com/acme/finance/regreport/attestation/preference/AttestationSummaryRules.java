package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public final class AttestationSummaryRules {
    private AttestationSummaryRules() {}

    public static AttestationSummaryValidator defaultAttestationSummaryValidator() {
        return new AttestationSummaryValidator(
                new ArrayList<>(List.of(
                        new AttestationSummaryNameLengthRule(1000),
                        new AttestationSummarySequenceRangeRule(64, 86400),
                        new AttestationSummaryMaximumRangeRule(6.7, 4292.3),
                        new AttestationSummaryRequiredCodeRule("attestation summary needs an entry"),
                        new AttestationSummaryRevisionRangeRule(16, 32))));
    }
}
