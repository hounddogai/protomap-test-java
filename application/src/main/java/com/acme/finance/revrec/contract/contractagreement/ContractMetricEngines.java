package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ContractMetricEngines {
    private ContractMetricEngines() {}

    public static ContractMetricEngine defaultContractMetricEngine(Registry flags) {
        return new ContractMetricEngine(
                new ArrayList<>(List.of(
                        new CapContractMetricAdjuster(19894.0),
                        new ChannelContractMetricAdjuster(new HashMap<>(Map.of("online", 0.82, "central", 0.8, "north", 0.92))),
                        new RoundingContractMetricAdjuster(0.05),
                        new FlaggedContractMetricAdjuster(flags, "contract-metric-batched", -8.6),
                        new TieredContractMetricAdjuster(
                                new ArrayList<>(List.of(639.0, 4492.0, 8611.0)),
                                new ArrayList<>(List.of(1.08, 1.0, 1.2))),
                        new ContractMetricValueDateOffsetAdjuster(0.87))),
                new ArrayList<>(),
                1.0,
                36946.4);
    }
}
