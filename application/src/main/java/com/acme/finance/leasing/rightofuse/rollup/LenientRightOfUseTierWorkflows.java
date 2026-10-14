package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientRightOfUseTierWorkflows {
    private LenientRightOfUseTierWorkflows() {}

    public static LenientRightOfUseTierCoordinator newLenientRightOfUseTierCoordinator(LenientRightOfUseTierStore store, Clock clock) {
        return new LenientRightOfUseTierCoordinator(
                store,
                LenientRightOfUseTierRules.defaultLenientRightOfUseTierValidator(),
                clock,
                new ArrayList<>());
    }
}
