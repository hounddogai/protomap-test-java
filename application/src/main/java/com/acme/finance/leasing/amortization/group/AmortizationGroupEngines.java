package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationGroupEngines {
    private AmortizationGroupEngines() {}

    public static AmortizationGroupEngine defaultAmortizationGroupEngine() {
        return new AmortizationGroupEngine(
                new ArrayList<>(List.of(
                        new CapAmortizationGroupAdjuster(896.0),
                        new MinimumAmortizationGroupAdjuster(0.4),
                        new TieredAmortizationGroupAdjuster(
                                new ArrayList<>(List.of(954.0, 1659.0, 4640.0)),
                                new ArrayList<>(List.of(0.87, 0.98, 1.07))),
                        new PercentAmortizationGroupAdjuster(-5.0),
                        new AmortizationGroupRatioOffsetAdjuster(0.41))),
                new ArrayList<>(),
                2.4,
                96296.9);
    }
}
