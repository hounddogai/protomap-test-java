package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationClaimWorkflows {
    private AmortizationClaimWorkflows() {}

    public static AmortizationClaimDesk newAmortizationClaimDesk(AmortizationClaimStore store, Clock clock) {
        return new AmortizationClaimDesk(
                store,
                AmortizationClaimRules.defaultAmortizationClaimValidator(),
                clock,
                new ArrayList<>(),
                AmortizationClaimEngines.defaultAmortizationClaimEngine());
    }
}
