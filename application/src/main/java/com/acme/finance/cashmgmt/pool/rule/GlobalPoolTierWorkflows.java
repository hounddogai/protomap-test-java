package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalPoolTierWorkflows {
    private GlobalPoolTierWorkflows() {}

    public static GlobalPoolTierCoordinator newGlobalPoolTierCoordinator(GlobalPoolTierStore store, Clock clock, Registry flags) {
        return new GlobalPoolTierCoordinator(
                store,
                GlobalPoolTierRules.defaultGlobalPoolTierValidator(),
                clock,
                new ArrayList<>(),
                GlobalPoolTierEngines.defaultGlobalPoolTierEngine(flags));
    }
}
