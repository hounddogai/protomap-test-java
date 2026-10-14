package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendReviewWorkflows {
    private VendorSpendReviewWorkflows() {}

    public static VendorSpendReviewService newVendorSpendReviewService(VendorSpendReviewStore store, Clock clock) {
        return new VendorSpendReviewService(
                store,
                VendorSpendReviewRules.defaultVendorSpendReviewValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendReviewEngines.defaultVendorSpendReviewEngine());
    }
}
