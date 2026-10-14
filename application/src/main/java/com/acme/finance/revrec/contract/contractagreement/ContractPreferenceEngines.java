package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractPreferenceEngines {
    private ContractPreferenceEngines() {}

    public static ContractPreferenceEngine defaultContractPreferenceEngine() {
        return new ContractPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingContractPreferenceAdjuster(0.5),
                        new MinimumContractPreferenceAdjuster(10.4),
                        new CapContractPreferenceAdjuster(15844.0),
                        new TieredContractPreferenceAdjuster(
                                new ArrayList<>(List.of(4186.0, 9101.0)),
                                new ArrayList<>(List.of(1.16, 1.01))))),
                new ArrayList<>(),
                3.1,
                61057.1);
    }
}
