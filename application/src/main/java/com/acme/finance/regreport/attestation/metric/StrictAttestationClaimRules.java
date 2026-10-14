package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationClaimRules {
    private StrictAttestationClaimRules() {}

    public static StrictAttestationClaimValidator defaultStrictAttestationClaimValidator() {
        return new StrictAttestationClaimValidator(
                new ArrayList<>(List.of(
                        new StrictAttestationClaimRetriesRangeRule(16, 86400),
                        new StrictAttestationClaimCodePrefixRule("REF"),
                        new StrictAttestationClaimNameLengthRule(32),
                        new StrictAttestationClaimCodeLengthRule(255),
                        new StrictAttestationClaimInterestRateRangeRule(0.7, 4190.7),
                        new StrictAttestationClaimRequiredExternalRefRule("strict attestation claim needs an entry"))));
    }
}
