package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAttestationClaimRules {
    private DefaultAttestationClaimRules() {}

    public static DefaultAttestationClaimValidator defaultDefaultAttestationClaimValidator() {
        return new DefaultAttestationClaimValidator(
                new ArrayList<>(List.of(
                        new DefaultAttestationClaimCostCenterLengthRule(32),
                        new DefaultAttestationClaimValueDateRangeRule(1000, 86400),
                        new DefaultAttestationClaimAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new DefaultAttestationClaimRequiredTitleRule("default attestation claim needs this field"))));
    }
}
