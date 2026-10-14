package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryVendorSpendBudgetWorkflows {
    private PrimaryVendorSpendBudgetWorkflows() {}

    public static PrimaryVendorSpendBudgetDesk newPrimaryVendorSpendBudgetDesk(PrimaryVendorSpendBudgetStore store, Clock clock) {
        return new PrimaryVendorSpendBudgetDesk(
                store,
                PrimaryVendorSpendBudgetRules.defaultPrimaryVendorSpendBudgetValidator(),
                clock,
                new ArrayList<>(),
                PrimaryVendorSpendBudgetEngines.defaultPrimaryVendorSpendBudgetEngine());
    }
}
