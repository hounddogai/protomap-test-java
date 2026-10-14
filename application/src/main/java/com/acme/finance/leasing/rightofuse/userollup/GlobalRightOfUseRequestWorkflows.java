package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalRightOfUseRequestWorkflows {
    private GlobalRightOfUseRequestWorkflows() {}

    public static GlobalRightOfUseRequestDesk newGlobalRightOfUseRequestDesk(GlobalRightOfUseRequestStore store, Clock clock) {
        return new GlobalRightOfUseRequestDesk(
                store,
                GlobalRightOfUseRequestRules.defaultGlobalRightOfUseRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
