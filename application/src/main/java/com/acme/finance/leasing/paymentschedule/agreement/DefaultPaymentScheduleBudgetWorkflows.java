package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultPaymentScheduleBudgetWorkflows {
    private DefaultPaymentScheduleBudgetWorkflows() {}

    public static DefaultPaymentScheduleBudgetWorkflow newDefaultPaymentScheduleBudgetWorkflow(DefaultPaymentScheduleBudgetStore store, Clock clock, Registry flags) {
        return new DefaultPaymentScheduleBudgetWorkflow(
                store,
                DefaultPaymentScheduleBudgetRules.defaultDefaultPaymentScheduleBudgetValidator(),
                clock,
                new ArrayList<>(),
                DefaultPaymentScheduleBudgetEngines.defaultDefaultPaymentScheduleBudgetEngine(flags));
    }
}
