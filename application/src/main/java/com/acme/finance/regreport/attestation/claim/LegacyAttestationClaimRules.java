package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAttestationClaimRules {
    private LegacyAttestationClaimRules() {}

    public static LegacyAttestationClaimValidator defaultLegacyAttestationClaimValidator() {
        return new LegacyAttestationClaimValidator(
                new ArrayList<>(List.of(
                        new LegacyAttestationClaimNameLengthRule(3600),
                        new LegacyAttestationClaimRequiredCodeRule("legacy attestation claim needs this field"),
                        new LegacyAttestationClaimBatchSizeRangeRule(120, 255),
                        new LegacyAttestationClaimWindowDaysRangeRule(32, 120),
                        new LegacyAttestationClaimLabelLengthRule(80))));
    }
}
