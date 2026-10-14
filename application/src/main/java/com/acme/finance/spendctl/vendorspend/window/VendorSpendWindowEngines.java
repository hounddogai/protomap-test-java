package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendWindowEngines {
    private VendorSpendWindowEngines() {}

    public static VendorSpendWindowEngine defaultVendorSpendWindowEngine() {
        return new VendorSpendWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingVendorSpendWindowAdjuster(0.05),
                        new PercentVendorSpendWindowAdjuster(24.8),
                        new MinimumVendorSpendWindowAdjuster(18.9))),
                new ArrayList<>(),
                4.9,
                99384.7);
    }
}
