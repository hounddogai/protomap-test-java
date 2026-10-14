package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public final class ContractRuleEngines {
    private ContractRuleEngines() {}

    public static ContractRuleEngine defaultContractRuleEngine() {
        return new ContractRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumContractRuleAdjuster(33.4),
                        new ContractRuleDiscountOffsetAdjuster(0.12),
                        new RoundingContractRuleAdjuster(0.05),
                        new CapContractRuleAdjuster(34291.0))),
                new ArrayList<>(),
                1.1,
                34790.1);
    }
}
