package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public final class FallbackContractExceptionRules {
    private FallbackContractExceptionRules() {}

    public static FallbackContractExceptionValidator defaultFallbackContractExceptionValidator() {
        return new FallbackContractExceptionValidator(
                new ArrayList<>(List.of(
                        new FallbackContractExceptionAllowedCounterpartyRule(
                                new ArrayList<>(List.of("manual", "batched", "lenient"))),
                        new FallbackContractExceptionUnitLengthRule(80),
                        new FallbackContractExceptionRequiredCodeRule("fallback contract exception needs this field"),
                        new FallbackContractExceptionRetriesRangeRule(120, 86400))));
    }
}
