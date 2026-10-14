package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendProposalWorkflows {
    private VendorSpendProposalWorkflows() {}

    public static VendorSpendProposalManager newVendorSpendProposalManager(VendorSpendProposalStore store, Clock clock) {
        return new VendorSpendProposalManager(
                store,
                VendorSpendProposalRules.defaultVendorSpendProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
