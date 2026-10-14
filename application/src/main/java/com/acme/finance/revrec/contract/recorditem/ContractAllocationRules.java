package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ContractAllocationRules {
    private ContractAllocationRules() {}

    public static ContractAllocationValidator defaultContractAllocationValidator() {
        return new ContractAllocationValidator(
                new ArrayList<>(List.of(
                        new ContractAllocationCodeLengthRule(16),
                        new ContractAllocationUpdatedAtRangeRule(255, 86400),
                        new ContractAllocationCodePrefixRule("REF"),
                        new ContractAllocationBudgetRangeRule(3.8, 3434.2))));
    }
}
