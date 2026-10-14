package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationBatchWorkflows {
    private AmortizationBatchWorkflows() {}

    public static AmortizationBatchDesk newAmortizationBatchDesk(AmortizationBatchStore store, Clock clock) {
        return new AmortizationBatchDesk(
                store,
                AmortizationBatchRules.defaultAmortizationBatchValidator(),
                clock,
                new ArrayList<>(),
                AmortizationBatchEngines.defaultAmortizationBatchEngine());
    }
}
