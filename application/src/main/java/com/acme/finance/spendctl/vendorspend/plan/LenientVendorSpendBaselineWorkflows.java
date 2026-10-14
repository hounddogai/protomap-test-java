package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientVendorSpendBaselineWorkflows {
    private LenientVendorSpendBaselineWorkflows() {}

    public static LenientVendorSpendBaselineManager newLenientVendorSpendBaselineManager(LenientVendorSpendBaselineStore store, Clock clock, Registry flags) {
        return new LenientVendorSpendBaselineManager(
                store,
                LenientVendorSpendBaselineRules.defaultLenientVendorSpendBaselineValidator(),
                clock,
                new ArrayList<>(),
                LenientVendorSpendBaselineEngines.defaultLenientVendorSpendBaselineEngine(flags));
    }
}
