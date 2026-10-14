package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAttestationScoreRules {
    private DefaultAttestationScoreRules() {}

    public static DefaultAttestationScoreValidator defaultDefaultAttestationScoreValidator() {
        return new DefaultAttestationScoreValidator(
                new ArrayList<>(List.of(
                        new DefaultAttestationScoreRequiredTitleRule("default attestation score needs this field"),
                        new DefaultAttestationScoreTitleLengthRule(1000),
                        new DefaultAttestationScoreCodeLengthRule(255),
                        new DefaultAttestationScoreMinimumRangeRule(3.1, 690.7),
                        new DefaultAttestationScoreCodePrefixRule("ACM"),
                        new DefaultAttestationScoreFloorValueRangeRule(3.0, 3755.0))));
    }
}
