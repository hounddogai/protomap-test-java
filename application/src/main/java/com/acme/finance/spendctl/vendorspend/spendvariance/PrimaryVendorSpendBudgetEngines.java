package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVendorSpendBudgetEngines {
    private PrimaryVendorSpendBudgetEngines() {}

    public static PrimaryVendorSpendBudgetEngine defaultPrimaryVendorSpendBudgetEngine() {
        return new PrimaryVendorSpendBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryVendorSpendBudgetAdjuster(-23.9),
                        new MinimumPrimaryVendorSpendBudgetAdjuster(45.5),
                        new PrimaryVendorSpendBudgetBatchSizeOffsetAdjuster(1.87),
                        new RoundingPrimaryVendorSpendBudgetAdjuster(0.25),
                        new CapPrimaryVendorSpendBudgetAdjuster(9747.0))),
                new ArrayList<>(),
                1.1,
                78884.1);
    }
}
