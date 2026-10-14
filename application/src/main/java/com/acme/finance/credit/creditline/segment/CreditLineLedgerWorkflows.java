package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineLedgerWorkflows {
    private CreditLineLedgerWorkflows() {}

    public static CreditLineLedgerCoordinator newCreditLineLedgerCoordinator(CreditLineLedgerStore store, Clock clock, Registry flags) {
        return new CreditLineLedgerCoordinator(
                store,
                CreditLineLedgerRules.defaultCreditLineLedgerValidator(),
                clock,
                new ArrayList<>(),
                CreditLineLedgerEngines.defaultCreditLineLedgerEngine(flags));
    }
}
