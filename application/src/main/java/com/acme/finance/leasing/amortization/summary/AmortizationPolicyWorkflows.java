package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationPolicyWorkflows {
    private AmortizationPolicyWorkflows() {}

    public static AmortizationPolicyDesk newAmortizationPolicyDesk(AmortizationPolicyStore store, Clock clock) {
        return new AmortizationPolicyDesk(
                store,
                AmortizationPolicyRules.defaultAmortizationPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
