package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationGroupWorkflows {
    private AmortizationGroupWorkflows() {}

    public static AmortizationGroupDesk newAmortizationGroupDesk(AmortizationGroupStore store, Clock clock) {
        return new AmortizationGroupDesk(
                store,
                AmortizationGroupRules.defaultAmortizationGroupValidator(),
                clock,
                new ArrayList<>(),
                AmortizationGroupEngines.defaultAmortizationGroupEngine());
    }
}
