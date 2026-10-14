package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractRollupEngines {
    private ContractRollupEngines() {}

    public static ContractRollupEngine defaultContractRollupEngine() {
        return new ContractRollupEngine(
                new ArrayList<>(List.of(
                        new ContractRollupBookingDateOffsetAdjuster(1.33),
                        new RoundingContractRollupAdjuster(0.1),
                        new MinimumContractRollupAdjuster(43.0),
                        new PercentContractRollupAdjuster(14.0),
                        new TitleContractRollupAdjuster(new HashMap<>(Map.of("central", 0.85))))),
                new ArrayList<>(),
                4.1,
                42409.8);
    }
}
