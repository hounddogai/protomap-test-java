package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralRecordWorkflows {
    private CollateralRecordWorkflows() {}

    public static CollateralRecordService newCollateralRecordService(CollateralRecordStore store, Clock clock, Registry flags) {
        return new CollateralRecordService(
                store,
                CollateralRecordRules.defaultCollateralRecordValidator(),
                clock,
                new ArrayList<>(),
                CollateralRecordEngines.defaultCollateralRecordEngine(flags));
    }
}
