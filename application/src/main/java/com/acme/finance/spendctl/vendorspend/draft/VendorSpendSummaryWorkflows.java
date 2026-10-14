package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendSummaryWorkflows {
    private VendorSpendSummaryWorkflows() {}

    public static VendorSpendSummaryWorkflow newVendorSpendSummaryWorkflow(VendorSpendSummaryStore store, Clock clock, Registry flags) {
        return new VendorSpendSummaryWorkflow(
                store,
                VendorSpendSummaryRules.defaultVendorSpendSummaryValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendSummaryEngines.defaultVendorSpendSummaryEngine(flags));
    }
}
