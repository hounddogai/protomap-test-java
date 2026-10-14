package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AccrualLedgerWorkflows {
    private AccrualLedgerWorkflows() {}

    public static AccrualLedgerCoordinator newAccrualLedgerCoordinator(AccrualLedgerStore store, Clock clock, Registry flags) {
        return new AccrualLedgerCoordinator(
                store,
                AccrualLedgerRules.defaultAccrualLedgerValidator(),
                clock,
                new ArrayList<>(),
                AccrualLedgerEngines.defaultAccrualLedgerEngine(flags));
    }
}
