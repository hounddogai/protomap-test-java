package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredNavThresholdWorkflows {
    private TieredNavThresholdWorkflows() {}

    public static TieredNavThresholdManager newTieredNavThresholdManager(TieredNavThresholdStore store, Clock clock) {
        return new TieredNavThresholdManager(
                store,
                TieredNavThresholdRules.defaultTieredNavThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
