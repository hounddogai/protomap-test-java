package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCovenantRecordRules {
    private FallbackCovenantRecordRules() {}

    public static FallbackCovenantRecordValidator defaultFallbackCovenantRecordValidator() {
        return new FallbackCovenantRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackCovenantRecordCodePrefixRule("REF"),
                        new FallbackCovenantRecordCodeLengthRule(1000),
                        new FallbackCovenantRecordCostRangeRule(1.8, 1787.5),
                        new FallbackCovenantRecordRequiredCodeRule("fallback covenant record needs this field"),
                        new FallbackCovenantRecordWeightRangeRule(3.6, 3434.1),
                        new FallbackCovenantRecordChannelLengthRule(1000))));
    }
}
