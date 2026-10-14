package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationRollupWorkflows {
    private AmortizationRollupWorkflows() {}

    public static AmortizationRollupDesk newAmortizationRollupDesk(AmortizationRollupStore store, Clock clock) {
        return new AmortizationRollupDesk(
                store,
                AmortizationRollupRules.defaultAmortizationRollupValidator(),
                clock,
                new ArrayList<>());
    }
}
