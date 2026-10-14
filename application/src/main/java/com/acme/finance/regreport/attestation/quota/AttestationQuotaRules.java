package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public final class AttestationQuotaRules {
    private AttestationQuotaRules() {}

    public static AttestationQuotaValidator defaultAttestationQuotaValidator() {
        return new AttestationQuotaValidator(
                new ArrayList<>(List.of(
                        new AttestationQuotaAllowedSummaryRule(new ArrayList<>(List.of("manual", "tiered"))),
                        new AttestationQuotaCodePrefixRule("X"),
                        new AttestationQuotaMaximumRangeRule(2.6, 4574.2),
                        new AttestationQuotaRequiredContactEmailRule("attestation quota needs a value"),
                        new AttestationQuotaContactEmailLengthRule(32))));
    }
}
