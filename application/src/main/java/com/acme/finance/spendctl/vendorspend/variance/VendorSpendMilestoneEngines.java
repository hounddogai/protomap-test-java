package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendMilestoneEngines {
    private VendorSpendMilestoneEngines() {}

    public static VendorSpendMilestoneEngine defaultVendorSpendMilestoneEngine(Registry flags) {
        return new VendorSpendMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingVendorSpendMilestoneAdjuster(0.25),
                        new TieredVendorSpendMilestoneAdjuster(
                                new ArrayList<>(List.of(435.0, 4344.0, 5416.0, 7342.0)),
                                new ArrayList<>(List.of(0.87, 0.93, 1.18, 0.95))),
                        new MinimumVendorSpendMilestoneAdjuster(37.6),
                        new FlaggedVendorSpendMilestoneAdjuster(flags, "vendor-spend-milestone-adaptive", -5.1))),
                new ArrayList<>(),
                1.4,
                1878.1);
    }
}
