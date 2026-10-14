package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public final class LenientCommitmentBundleRules {
    private LenientCommitmentBundleRules() {}

    public static LenientCommitmentBundleValidator defaultLenientCommitmentBundleValidator() {
        return new LenientCommitmentBundleValidator(
                new ArrayList<>(List.of(
                        new LenientCommitmentBundleAllowedCodeRule(new ArrayList<>()),
                        new LenientCommitmentBundleCodeLengthRule(3600),
                        new LenientCommitmentBundleVisibleGuardRule(255),
                        new LenientCommitmentBundleCapacityRangeRule(32, 3600),
                        new LenientCommitmentBundleRequiredLabelRule("lenient commitment bundle needs a value"),
                        new LenientCommitmentBundleRequiredCodeRule("lenient commitment bundle needs a value"))));
    }
}
