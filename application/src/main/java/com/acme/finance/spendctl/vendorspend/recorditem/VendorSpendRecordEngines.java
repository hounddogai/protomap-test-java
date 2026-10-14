package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendRecordEngines {
    private VendorSpendRecordEngines() {}

    public static VendorSpendRecordEngine defaultVendorSpendRecordEngine(Registry flags) {
        return new VendorSpendRecordEngine(
                new ArrayList<>(List.of(
                        new PercentVendorSpendRecordAdjuster(-9.0),
                        new CapVendorSpendRecordAdjuster(22704.0),
                        new RoundingVendorSpendRecordAdjuster(0.05),
                        new FlaggedVendorSpendRecordAdjuster(flags, "vendor-spend-record-regional", -3.9))),
                new ArrayList<>(),
                2.4,
                46655.9);
    }
}
