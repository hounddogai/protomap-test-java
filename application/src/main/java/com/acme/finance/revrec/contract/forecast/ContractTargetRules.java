package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractTargetRules {
    private ContractTargetRules() {}

    public static ContractTargetValidator defaultContractTargetValidator() {
        return new ContractTargetValidator(
                new ArrayList<>(List.of(
                        new ContractTargetCeilingRangeRule(7.5, 3309.5),
                        new ContractTargetRequiredLedgerCodeRule("contract target needs this field"),
                        new ContractTargetRequiredLabelRule("contract target needs an entry"),
                        new ContractTargetRequiredCodeRule("contract target needs this field"),
                        new ContractTargetLabelLengthRule(86400))));
    }
}
