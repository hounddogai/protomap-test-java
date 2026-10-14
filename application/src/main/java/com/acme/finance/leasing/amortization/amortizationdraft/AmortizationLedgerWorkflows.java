package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationLedgerWorkflows {
    private AmortizationLedgerWorkflows() {}

    public static AmortizationLedgerCoordinator newAmortizationLedgerCoordinator(AmortizationLedgerStore store, Clock clock) {
        return new AmortizationLedgerCoordinator(
                store,
                AmortizationLedgerRules.defaultAmortizationLedgerValidator(),
                clock,
                new ArrayList<>(),
                AmortizationLedgerEngines.defaultAmortizationLedgerEngine());
    }
}
