package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionMappingWorkflows {
    private CashPositionMappingWorkflows() {}

    public static CashPositionMappingService newCashPositionMappingService(CashPositionMappingStore store, Clock clock, Registry flags) {
        return new CashPositionMappingService(
                store,
                CashPositionMappingRules.defaultCashPositionMappingValidator(),
                clock,
                new ArrayList<>(),
                CashPositionMappingEngines.defaultCashPositionMappingEngine(flags));
    }
}
