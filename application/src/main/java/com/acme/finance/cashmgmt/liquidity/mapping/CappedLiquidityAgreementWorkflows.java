package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedLiquidityAgreementWorkflows {
    private CappedLiquidityAgreementWorkflows() {}

    public static CappedLiquidityAgreementWorkflow newCappedLiquidityAgreementWorkflow(CappedLiquidityAgreementStore store, Clock clock, Registry flags) {
        return new CappedLiquidityAgreementWorkflow(
                store,
                CappedLiquidityAgreementRules.defaultCappedLiquidityAgreementValidator(),
                clock,
                new ArrayList<>(),
                CappedLiquidityAgreementEngines.defaultCappedLiquidityAgreementEngine(flags));
    }
}
