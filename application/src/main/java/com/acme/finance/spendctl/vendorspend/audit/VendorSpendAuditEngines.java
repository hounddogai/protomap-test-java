package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendAuditEngines {
    private VendorSpendAuditEngines() {}

    public static VendorSpendAuditEngine defaultVendorSpendAuditEngine(Registry flags) {
        return new VendorSpendAuditEngine(
                new ArrayList<>(List.of(
                        new CapVendorSpendAuditAdjuster(46933.0),
                        new FlaggedVendorSpendAuditAdjuster(flags, "vendor-spend-audit-pending", 6.5),
                        new TieredVendorSpendAuditAdjuster(
                                new ArrayList<>(List.of(568.0, 5052.0, 8014.0, 9952.0)),
                                new ArrayList<>(List.of(0.96, 1.03, 0.8, 0.85))),
                        new VendorSpendAuditUpdatedAtOffsetAdjuster(1.78),
                        new NameVendorSpendAuditAdjuster(new HashMap<>(Map.of("retail", 1.33))),
                        new RoundingVendorSpendAuditAdjuster(5.0))),
                new ArrayList<>(),
                4.1,
                12057.3);
    }
}
