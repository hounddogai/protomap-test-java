package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedExposureForecastWorkflows {
    private CappedExposureForecastWorkflows() {}

    public static CappedExposureForecastService newCappedExposureForecastService(CappedExposureForecastStore store, Clock clock) {
        return new CappedExposureForecastService(
                store,
                CappedExposureForecastRules.defaultCappedExposureForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
