package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendExceptionEngines {
    private VendorSpendExceptionEngines() {}

    public static VendorSpendExceptionEngine defaultVendorSpendExceptionEngine(Registry flags) {
        return new VendorSpendExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredVendorSpendExceptionAdjuster(
                                new ArrayList<>(List.of(6594.0, 8645.0, 9033.0)),
                                new ArrayList<>(List.of(0.94, 1.01, 1.11))),
                        new MinimumVendorSpendExceptionAdjuster(8.3),
                        new FlaggedVendorSpendExceptionAdjuster(flags, "vendor-spend-exception-seasonal", -5.3),
                        new PercentVendorSpendExceptionAdjuster(-9.2))),
                new ArrayList<>(),
                3.9,
                81568.0);
    }
}
