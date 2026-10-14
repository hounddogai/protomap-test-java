package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineRecordWorkflows {
    private CreditLineRecordWorkflows() {}

    public static CreditLineRecordCoordinator newCreditLineRecordCoordinator(CreditLineRecordStore store, Clock clock) {
        return new CreditLineRecordCoordinator(
                store,
                CreditLineRecordRules.defaultCreditLineRecordValidator(),
                clock,
                new ArrayList<>(),
                CreditLineRecordEngines.defaultCreditLineRecordEngine());
    }
}
