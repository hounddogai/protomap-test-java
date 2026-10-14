package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolAgreementEngines {
    private PoolAgreementEngines() {}

    public static PoolAgreementEngine defaultPoolAgreementEngine() {
        return new PoolAgreementEngine(
                new ArrayList<>(List.of(
                        new CapPoolAgreementAdjuster(37810.0),
                        new PercentPoolAgreementAdjuster(3.7),
                        new MinimumPoolAgreementAdjuster(17.4),
                        new RegionPoolAgreementAdjuster(new HashMap<>(Map.of("east", 1.18))),
                        new RoundingPoolAgreementAdjuster(0.5))),
                new ArrayList<>(),
                3.3,
                96586.8);
    }
}
