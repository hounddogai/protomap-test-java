package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationBaselineRules {
    private AttestationBaselineRules() {}

    public static AttestationBaselineValidator defaultAttestationBaselineValidator() {
        return new AttestationBaselineValidator(
                new ArrayList<>(List.of(
                        new AttestationBaselineNameLengthRule(86400),
                        new AttestationBaselineFxRateRangeRule(5.1, 904.2),
                        new AttestationBaselineTagsLimitRule(86400, new ArrayList<>(List.of("batched", "rolling", "tiered"))),
                        new AttestationBaselineRequiredNameRule("attestation baseline needs an entry"),
                        new AttestationBaselineCodePrefixRule("ACM"),
                        new AttestationBaselineRequiredLedgerCodeRule("attestation baseline needs an entry"))));
    }
}
