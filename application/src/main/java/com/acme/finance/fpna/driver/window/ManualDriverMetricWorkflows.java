package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualDriverMetricWorkflows {
    private ManualDriverMetricWorkflows() {}

    public static ManualDriverMetricService newManualDriverMetricService(ManualDriverMetricStore store, Clock clock) {
        return new ManualDriverMetricService(
                store,
                ManualDriverMetricRules.defaultManualDriverMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
