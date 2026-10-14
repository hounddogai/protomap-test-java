package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientFundBatchWorkflows {
    private LenientFundBatchWorkflows() {}

    public static LenientFundBatchService newLenientFundBatchService(LenientFundBatchStore store, Clock clock) {
        return new LenientFundBatchService(
                store,
                LenientFundBatchRules.defaultLenientFundBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
