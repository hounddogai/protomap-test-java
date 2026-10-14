package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ContractRollupRules {
    private ContractRollupRules() {}

    public static ContractRollupValidator defaultContractRollupValidator() {
        return new ContractRollupValidator(
                new ArrayList<>(List.of(
                        new ContractRollupTitleLengthRule(64),
                        new ContractRollupRequiredCodeRule("contract rollup needs a value"),
                        new ContractRollupCodeLengthRule(32),
                        new ContractRollupBookingDateRangeRule(16, 32))));
    }
}
