package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ContractCycleRules {
    private ContractCycleRules() {}

    public static ContractCycleValidator defaultContractCycleValidator() {
        return new ContractCycleValidator(
                new ArrayList<>(List.of(
                        new ContractCycleRequiredCodeRule("contract cycle needs this field"),
                        new ContractCycleRequiredLabelRule("contract cycle needs an entry"),
                        new ContractCycleWindowDaysRangeRule(16, 86400),
                        new ContractCycleCodeLengthRule(255))));
    }
}
