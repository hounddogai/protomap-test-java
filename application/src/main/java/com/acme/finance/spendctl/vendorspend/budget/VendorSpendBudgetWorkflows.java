package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendBudgetWorkflows {
    private VendorSpendBudgetWorkflows() {}

    public static VendorSpendBudgetCoordinator newVendorSpendBudgetCoordinator(VendorSpendBudgetStore store, Clock clock) {
        return new VendorSpendBudgetCoordinator(
                store,
                VendorSpendBudgetRules.defaultVendorSpendBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
