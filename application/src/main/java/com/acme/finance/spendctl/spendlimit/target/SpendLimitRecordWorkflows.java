package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitRecordWorkflows {
    private SpendLimitRecordWorkflows() {}

    public static SpendLimitRecordDesk newSpendLimitRecordDesk(SpendLimitRecordStore store, Clock clock) {
        return new SpendLimitRecordDesk(
                store,
                SpendLimitRecordRules.defaultSpendLimitRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
