package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseExceptionWorkflows {
    private RightOfUseExceptionWorkflows() {}

    public static RightOfUseExceptionService newRightOfUseExceptionService(RightOfUseExceptionStore store, Clock clock) {
        return new RightOfUseExceptionService(
                store,
                RightOfUseExceptionRules.defaultRightOfUseExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
