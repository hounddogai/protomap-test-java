package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationDraftWorkflows {
    private AmortizationDraftWorkflows() {}

    public static AmortizationDraftDesk newAmortizationDraftDesk(AmortizationDraftStore store, Clock clock, Registry flags) {
        return new AmortizationDraftDesk(
                store,
                AmortizationDraftRules.defaultAmortizationDraftValidator(),
                clock,
                new ArrayList<>(),
                AmortizationDraftEngines.defaultAmortizationDraftEngine(flags));
    }
}
