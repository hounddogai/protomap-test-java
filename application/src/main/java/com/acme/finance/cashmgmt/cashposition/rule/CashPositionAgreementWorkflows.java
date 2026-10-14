package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionAgreementWorkflows {
    private CashPositionAgreementWorkflows() {}

    public static CashPositionAgreementCoordinator newCashPositionAgreementCoordinator(CashPositionAgreementStore store, Clock clock, Registry flags) {
        return new CashPositionAgreementCoordinator(
                store,
                CashPositionAgreementRules.defaultCashPositionAgreementValidator(),
                clock,
                new ArrayList<>(),
                CashPositionAgreementEngines.defaultCashPositionAgreementEngine(flags));
    }
}
