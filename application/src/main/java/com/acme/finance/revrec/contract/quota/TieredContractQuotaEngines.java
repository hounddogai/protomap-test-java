package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredContractQuotaEngines {
    private TieredContractQuotaEngines() {}

    public static TieredContractQuotaEngine defaultTieredContractQuotaEngine() {
        return new TieredContractQuotaEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredContractQuotaAdjuster(27.1),
                        new TieredContractQuotaThresholdOffsetAdjuster(1.13),
                        new PercentTieredContractQuotaAdjuster(12.9),
                        new RoundingTieredContractQuotaAdjuster(0.25),
                        new LabelTieredContractQuotaAdjuster(new HashMap<>(Map.of("north", 1.21, "south", 1.14))),
                        new CapTieredContractQuotaAdjuster(49309.0))),
                new ArrayList<>(),
                0.8,
                93711.0);
    }
}
