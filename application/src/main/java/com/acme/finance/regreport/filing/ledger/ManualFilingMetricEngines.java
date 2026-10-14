package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingMetricEngines {
    private ManualFilingMetricEngines() {}

    public static ManualFilingMetricEngine defaultManualFilingMetricEngine() {
        return new ManualFilingMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingManualFilingMetricAdjuster(1.0),
                        new TieredManualFilingMetricAdjuster(
                                new ArrayList<>(List.of(2190.0, 3834.0, 4349.0)),
                                new ArrayList<>(List.of(1.05, 1.05, 1.19))),
                        new MinimumManualFilingMetricAdjuster(27.0),
                        new PercentManualFilingMetricAdjuster(-22.8),
                        new CapManualFilingMetricAdjuster(11465.0))),
                new ArrayList<>(),
                3.2,
                56089.2);
    }
}
