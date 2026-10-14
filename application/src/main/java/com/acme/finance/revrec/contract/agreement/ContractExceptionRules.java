package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractExceptionRules {
    private ContractExceptionRules() {}

    public static ContractExceptionValidator defaultContractExceptionValidator() {
        return new ContractExceptionValidator(
                new ArrayList<>(List.of(
                        new ContractExceptionLimitRangeRule(80, 255),
                        new ContractExceptionAllowedNameRule(new ArrayList<>(List.of("scheduled", "global", "strict"))),
                        new ContractExceptionCostRangeRule(0.9, 2048.6))));
    }
}
