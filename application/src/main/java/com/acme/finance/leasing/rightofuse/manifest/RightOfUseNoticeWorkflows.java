package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseNoticeWorkflows {
    private RightOfUseNoticeWorkflows() {}

    public static RightOfUseNoticeDesk newRightOfUseNoticeDesk(RightOfUseNoticeStore store, Clock clock) {
        return new RightOfUseNoticeDesk(
                store,
                RightOfUseNoticeRules.defaultRightOfUseNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
