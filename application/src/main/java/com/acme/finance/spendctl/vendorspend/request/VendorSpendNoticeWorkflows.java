package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendNoticeWorkflows {
    private VendorSpendNoticeWorkflows() {}

    public static VendorSpendNoticeService newVendorSpendNoticeService(VendorSpendNoticeStore store, Clock clock) {
        return new VendorSpendNoticeService(
                store,
                VendorSpendNoticeRules.defaultVendorSpendNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
