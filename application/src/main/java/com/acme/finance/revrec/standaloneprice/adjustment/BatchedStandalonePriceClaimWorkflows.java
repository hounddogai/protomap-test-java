package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedStandalonePriceClaimWorkflows {
    private BatchedStandalonePriceClaimWorkflows() {}

    public static BatchedStandalonePriceClaimWorkflow newBatchedStandalonePriceClaimWorkflow(BatchedStandalonePriceClaimStore store, Clock clock, Registry flags) {
        return new BatchedStandalonePriceClaimWorkflow(
                store,
                BatchedStandalonePriceClaimRules.defaultBatchedStandalonePriceClaimValidator(),
                clock,
                new ArrayList<>(),
                BatchedStandalonePriceClaimEngines.defaultBatchedStandalonePriceClaimEngine(flags));
    }
}
