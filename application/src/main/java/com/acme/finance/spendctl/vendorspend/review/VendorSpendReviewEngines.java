package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendReviewEngines {
    private VendorSpendReviewEngines() {}

    public static VendorSpendReviewEngine defaultVendorSpendReviewEngine() {
        return new VendorSpendReviewEngine(
                new ArrayList<>(List.of(
                        new CapVendorSpendReviewAdjuster(44618.0),
                        new MinimumVendorSpendReviewAdjuster(24.1),
                        new RoundingVendorSpendReviewAdjuster(0.25))),
                new ArrayList<>(),
                1.4,
                39957.9);
    }
}
