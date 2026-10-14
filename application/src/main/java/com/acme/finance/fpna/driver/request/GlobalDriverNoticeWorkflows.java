package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalDriverNoticeWorkflows {
    private GlobalDriverNoticeWorkflows() {}

    public static GlobalDriverNoticeManager newGlobalDriverNoticeManager(GlobalDriverNoticeStore store, Clock clock) {
        return new GlobalDriverNoticeManager(
                store,
                GlobalDriverNoticeRules.defaultGlobalDriverNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
