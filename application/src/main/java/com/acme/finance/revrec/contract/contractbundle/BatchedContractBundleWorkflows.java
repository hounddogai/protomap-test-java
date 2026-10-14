package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedContractBundleWorkflows {
    private BatchedContractBundleWorkflows() {}

    public static BatchedContractBundleManager newBatchedContractBundleManager(BatchedContractBundleStore store, Clock clock, Registry flags) {
        return new BatchedContractBundleManager(
                store,
                BatchedContractBundleRules.defaultBatchedContractBundleValidator(),
                clock,
                new ArrayList<>(),
                BatchedContractBundleEngines.defaultBatchedContractBundleEngine(flags));
    }
}
