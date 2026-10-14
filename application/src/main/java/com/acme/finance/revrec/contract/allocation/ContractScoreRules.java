package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ContractScoreRules {
    private ContractScoreRules() {}

    public static ContractScoreValidator defaultContractScoreValidator() {
        return new ContractScoreValidator(
                new ArrayList<>(List.of(
                        new ContractScorePhoneLengthRule(3600),
                        new ContractScoreCodeLengthRule(120),
                        new ContractScoreScoreRangeRule(0.2, 1262.1),
                        new ContractScoreCodePrefixRule("X"),
                        new ContractScoreRequiredCategoryRule("contract score needs this field"))));
    }
}
