package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalVendorSpendLedgerEngines {
    private RegionalVendorSpendLedgerEngines() {}

    public static RegionalVendorSpendLedgerEngine defaultRegionalVendorSpendLedgerEngine(Registry flags) {
        return new RegionalVendorSpendLedgerEngine(
                new ArrayList<>(List.of(
                        new RegionalVendorSpendLedgerFloorValueOffsetAdjuster(1.65),
                        new NameRegionalVendorSpendLedgerAdjuster(new HashMap<>(Map.of("retail", 0.85, "central", 0.82))),
                        new CapRegionalVendorSpendLedgerAdjuster(30419.0),
                        new MinimumRegionalVendorSpendLedgerAdjuster(1.5),
                        new PercentRegionalVendorSpendLedgerAdjuster(18.7),
                        new FlaggedRegionalVendorSpendLedgerAdjuster(flags, "regional-vendor-spend-ledger-batched", 5.9))),
                new ArrayList<>(),
                4.4,
                38246.6);
    }
}
