package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseTierWorkflows {
    private RightOfUseTierWorkflows() {}

    public static RightOfUseTierDesk newRightOfUseTierDesk(RightOfUseTierStore store, Clock clock) {
        return new RightOfUseTierDesk(
                store,
                RightOfUseTierRules.defaultRightOfUseTierValidator(),
                clock,
                new ArrayList<>());
    }
}
