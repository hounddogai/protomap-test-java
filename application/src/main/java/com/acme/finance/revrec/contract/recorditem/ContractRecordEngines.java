package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractRecordEngines {
    private ContractRecordEngines() {}

    public static ContractRecordEngine defaultContractRecordEngine() {
        return new ContractRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingContractRecordAdjuster(1.0),
                        new LabelContractRecordAdjuster(new HashMap<>(Map.of("online", 1.15))),
                        new PercentContractRecordAdjuster(18.2),
                        new ContractRecordRateOffsetAdjuster(0.05),
                        new MinimumContractRecordAdjuster(7.2))),
                new ArrayList<>(),
                3.5,
                49068.9);
    }
}
