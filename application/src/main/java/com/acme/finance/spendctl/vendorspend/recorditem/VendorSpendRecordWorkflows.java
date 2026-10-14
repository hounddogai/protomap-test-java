package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendRecordWorkflows {
    private VendorSpendRecordWorkflows() {}

    public static VendorSpendRecordDesk newVendorSpendRecordDesk(VendorSpendRecordStore store, Clock clock, Registry flags) {
        return new VendorSpendRecordDesk(
                store,
                VendorSpendRecordRules.defaultVendorSpendRecordValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendRecordEngines.defaultVendorSpendRecordEngine(flags));
    }
}
