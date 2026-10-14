package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendScheduleWorkflows {
    private VendorSpendScheduleWorkflows() {}

    public static VendorSpendScheduleDesk newVendorSpendScheduleDesk(VendorSpendScheduleStore store, Clock clock) {
        return new VendorSpendScheduleDesk(
                store,
                VendorSpendScheduleRules.defaultVendorSpendScheduleValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendScheduleEngines.defaultVendorSpendScheduleEngine());
    }
}
