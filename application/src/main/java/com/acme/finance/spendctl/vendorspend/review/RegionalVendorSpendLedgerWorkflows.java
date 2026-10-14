package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalVendorSpendLedgerWorkflows {
    private RegionalVendorSpendLedgerWorkflows() {}

    public static RegionalVendorSpendLedgerService newRegionalVendorSpendLedgerService(RegionalVendorSpendLedgerStore store, Clock clock, Registry flags) {
        return new RegionalVendorSpendLedgerService(
                store,
                RegionalVendorSpendLedgerRules.defaultRegionalVendorSpendLedgerValidator(),
                clock,
                new ArrayList<>(),
                RegionalVendorSpendLedgerEngines.defaultRegionalVendorSpendLedgerEngine(flags));
    }
}
