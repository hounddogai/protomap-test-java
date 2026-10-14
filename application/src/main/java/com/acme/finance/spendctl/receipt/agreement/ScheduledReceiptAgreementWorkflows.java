package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledReceiptAgreementWorkflows {
    private ScheduledReceiptAgreementWorkflows() {}

    public static ScheduledReceiptAgreementWorkflow newScheduledReceiptAgreementWorkflow(ScheduledReceiptAgreementStore store, Clock clock, Registry flags) {
        return new ScheduledReceiptAgreementWorkflow(
                store,
                ScheduledReceiptAgreementRules.defaultScheduledReceiptAgreementValidator(),
                clock,
                new ArrayList<>(),
                ScheduledReceiptAgreementEngines.defaultScheduledReceiptAgreementEngine(flags));
    }
}
