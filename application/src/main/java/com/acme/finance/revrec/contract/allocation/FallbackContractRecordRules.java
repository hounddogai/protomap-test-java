package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public final class FallbackContractRecordRules {
    private FallbackContractRecordRules() {}

    public static FallbackContractRecordValidator defaultFallbackContractRecordValidator() {
        return new FallbackContractRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackContractRecordRequiredNameRule("fallback contract record needs this field"),
                        new FallbackContractRecordWeightRangeRule(7.5, 1392.1),
                        new FallbackContractRecordBatchSizeRangeRule(32, 80),
                        new FallbackContractRecordNameLengthRule(80))));
    }
}
