package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractSegmentEngines {
    private ContractSegmentEngines() {}

    public static ContractSegmentEngine defaultContractSegmentEngine() {
        return new ContractSegmentEngine(
                new ArrayList<>(List.of(
                        new CapContractSegmentAdjuster(49173.0),
                        new RoundingContractSegmentAdjuster(0.5),
                        new MinimumContractSegmentAdjuster(5.4))),
                new ArrayList<>(),
                3.5,
                28212.8);
    }
}
