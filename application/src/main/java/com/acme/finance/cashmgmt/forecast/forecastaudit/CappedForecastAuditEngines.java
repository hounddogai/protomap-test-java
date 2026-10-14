package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedForecastAuditEngines {
    private CappedForecastAuditEngines() {}

    public static CappedForecastAuditEngine defaultCappedForecastAuditEngine(Registry flags) {
        return new CappedForecastAuditEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedForecastAuditAdjuster(5.0),
                        new FlaggedCappedForecastAuditAdjuster(flags, "capped-forecast-audit-lenient", 2.7),
                        new TieredCappedForecastAuditAdjuster(
                                new ArrayList<>(List.of(2976.0, 3657.0, 9165.0)),
                                new ArrayList<>(List.of(0.86, 0.95, 1.13))),
                        new CappedForecastAuditInterestRateOffsetAdjuster(0.11))),
                new ArrayList<>(),
                2.8,
                97698.1);
    }
}
