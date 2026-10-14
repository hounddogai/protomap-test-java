package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public final class ContractBatchRules {
    private ContractBatchRules() {}

    public static ContractBatchValidator defaultContractBatchValidator() {
        return new ContractBatchValidator(
                new ArrayList<>(List.of(
                        new ContractBatchTitleLengthRule(80),
                        new ContractBatchAllowedCodeRule(new ArrayList<>(List.of("regional", "manual", "strict"))),
                        new ContractBatchCountryLengthRule(1000),
                        new ContractBatchCodePrefixRule("REF"),
                        new ContractBatchCeilingRangeRule(6.1, 3057.1),
                        new ContractBatchPinnedGuardRule(4.6))));
    }
}
