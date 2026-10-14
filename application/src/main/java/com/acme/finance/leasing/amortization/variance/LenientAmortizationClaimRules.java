package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public final class LenientAmortizationClaimRules {
    private LenientAmortizationClaimRules() {}

    public static LenientAmortizationClaimValidator defaultLenientAmortizationClaimValidator() {
        return new LenientAmortizationClaimValidator(
                new ArrayList<>(List.of(
                        new LenientAmortizationClaimAllowedExternalRefRule(new ArrayList<>(List.of("adaptive", "pending"))),
                        new LenientAmortizationClaimRequiredCodeRule("lenient amortization claim needs this field"),
                        new LenientAmortizationClaimRevisionRangeRule(64, 255),
                        new LenientAmortizationClaimNotesLengthRule(16),
                        new LenientAmortizationClaimRequiredNotesRule("lenient amortization claim needs this field"),
                        new LenientAmortizationClaimFxRateRangeRule(8.7, 5001.3))));
    }
}
