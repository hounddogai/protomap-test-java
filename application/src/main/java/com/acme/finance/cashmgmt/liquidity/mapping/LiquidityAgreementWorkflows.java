package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityAgreementWorkflows {
    private LiquidityAgreementWorkflows() {}

    public static LiquidityAgreementDesk newLiquidityAgreementDesk(LiquidityAgreementStore store, Clock clock) {
        return new LiquidityAgreementDesk(
                store,
                LiquidityAgreementRules.defaultLiquidityAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
