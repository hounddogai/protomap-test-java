package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendDigestEngines {
    private VendorSpendDigestEngines() {}

    public static VendorSpendDigestEngine defaultVendorSpendDigestEngine() {
        return new VendorSpendDigestEngine(
                new ArrayList<>(List.of(
                        new CapVendorSpendDigestAdjuster(30488.0),
                        new ChannelVendorSpendDigestAdjuster(new HashMap<>(Map.of("retail", 1.26))),
                        new VendorSpendDigestBatchSizeOffsetAdjuster(1.77))),
                new ArrayList<>(),
                2.1,
                78958.2);
    }
}
