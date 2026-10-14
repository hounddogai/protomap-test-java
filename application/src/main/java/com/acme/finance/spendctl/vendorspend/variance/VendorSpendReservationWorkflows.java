package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendReservationWorkflows {
    private VendorSpendReservationWorkflows() {}

    public static VendorSpendReservationCoordinator newVendorSpendReservationCoordinator(VendorSpendReservationStore store, Clock clock, Registry flags) {
        return new VendorSpendReservationCoordinator(
                store,
                VendorSpendReservationRules.defaultVendorSpendReservationValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendReservationEngines.defaultVendorSpendReservationEngine(flags));
    }
}
