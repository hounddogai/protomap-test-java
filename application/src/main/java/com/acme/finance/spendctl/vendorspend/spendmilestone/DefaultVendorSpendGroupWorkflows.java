package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultVendorSpendGroupWorkflows {
    private DefaultVendorSpendGroupWorkflows() {}

    public static DefaultVendorSpendGroupDesk newDefaultVendorSpendGroupDesk(DefaultVendorSpendGroupStore store, Clock clock) {
        return new DefaultVendorSpendGroupDesk(
                store,
                DefaultVendorSpendGroupRules.defaultDefaultVendorSpendGroupValidator(),
                clock,
                new ArrayList<>(),
                DefaultVendorSpendGroupEngines.defaultDefaultVendorSpendGroupEngine());
    }
}
