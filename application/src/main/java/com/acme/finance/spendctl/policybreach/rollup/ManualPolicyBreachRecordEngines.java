package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ManualPolicyBreachRecordEngines {
    private ManualPolicyBreachRecordEngines() {}

    public static ManualPolicyBreachRecordEngine defaultManualPolicyBreachRecordEngine() {
        return new ManualPolicyBreachRecordEngine(
                new ArrayList<>(List.of(
                        new CapManualPolicyBreachRecordAdjuster(41310.0),
                        new TieredManualPolicyBreachRecordAdjuster(
                                new ArrayList<>(List.of(8899.0, 8977.0)),
                                new ArrayList<>(List.of(1.13, 0.95))),
                        new PercentManualPolicyBreachRecordAdjuster(1.5))),
                new ArrayList<>(),
                3.5,
                87414.5);
    }
}
