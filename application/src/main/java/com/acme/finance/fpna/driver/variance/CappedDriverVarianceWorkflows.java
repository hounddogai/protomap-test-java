package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedDriverVarianceWorkflows {
    private CappedDriverVarianceWorkflows() {}

    public static CappedDriverVarianceManager newCappedDriverVarianceManager(CappedDriverVarianceStore store, Clock clock) {
        return new CappedDriverVarianceManager(
                store,
                CappedDriverVarianceRules.defaultCappedDriverVarianceValidator(),
                clock,
                new ArrayList<>(),
                CappedDriverVarianceEngines.defaultCappedDriverVarianceEngine());
    }
}
