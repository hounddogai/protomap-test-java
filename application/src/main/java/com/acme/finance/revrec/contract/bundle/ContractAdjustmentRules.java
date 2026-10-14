package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ContractAdjustmentRules {
    private ContractAdjustmentRules() {}

    public static ContractAdjustmentValidator defaultContractAdjustmentValidator() {
        return new ContractAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ContractAdjustmentRequiredLabelRule("contract adjustment needs a value"),
                        new ContractAdjustmentLabelLengthRule(80),
                        new ContractAdjustmentRequiredCodeRule("contract adjustment needs an entry"))));
    }
}
