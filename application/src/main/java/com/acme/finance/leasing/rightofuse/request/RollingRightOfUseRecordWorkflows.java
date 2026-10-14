package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingRightOfUseRecordWorkflows {
    private RollingRightOfUseRecordWorkflows() {}

    public static RollingRightOfUseRecordDesk newRollingRightOfUseRecordDesk(RollingRightOfUseRecordStore store, Clock clock, Registry flags) {
        return new RollingRightOfUseRecordDesk(
                store,
                RollingRightOfUseRecordRules.defaultRollingRightOfUseRecordValidator(),
                clock,
                new ArrayList<>(),
                RollingRightOfUseRecordEngines.defaultRollingRightOfUseRecordEngine(flags));
    }
}
