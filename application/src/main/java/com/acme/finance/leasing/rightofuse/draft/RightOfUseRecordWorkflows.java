package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUseRecordWorkflows {
    private RightOfUseRecordWorkflows() {}

    public static RightOfUseRecordService newRightOfUseRecordService(RightOfUseRecordStore store, Clock clock, Registry flags) {
        return new RightOfUseRecordService(
                store,
                RightOfUseRecordRules.defaultRightOfUseRecordValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseRecordEngines.defaultRightOfUseRecordEngine(flags));
    }
}
