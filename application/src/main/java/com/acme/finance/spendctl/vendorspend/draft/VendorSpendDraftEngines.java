package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendDraftEngines {
    private VendorSpendDraftEngines() {}

    public static VendorSpendDraftEngine defaultVendorSpendDraftEngine(Registry flags) {
        return new VendorSpendDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingVendorSpendDraftAdjuster(0.05),
                        new MinimumVendorSpendDraftAdjuster(18.6),
                        new CapVendorSpendDraftAdjuster(16813.0),
                        new VendorSpendDraftRetriesOffsetAdjuster(0.46),
                        new PercentVendorSpendDraftAdjuster(-20.7),
                        new FlaggedVendorSpendDraftAdjuster(flags, "vendor-spend-draft-strict", 7.7))),
                new ArrayList<>(),
                3.1,
                98341.7);
    }
}
