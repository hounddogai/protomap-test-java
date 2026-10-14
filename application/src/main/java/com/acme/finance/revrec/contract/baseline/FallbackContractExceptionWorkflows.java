package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackContractExceptionWorkflows {
    private FallbackContractExceptionWorkflows() {}

    public static FallbackContractExceptionWorkflow newFallbackContractExceptionWorkflow(FallbackContractExceptionStore store, Clock clock, Registry flags) {
        return new FallbackContractExceptionWorkflow(
                store,
                FallbackContractExceptionRules.defaultFallbackContractExceptionValidator(),
                clock,
                new ArrayList<>(),
                FallbackContractExceptionEngines.defaultFallbackContractExceptionEngine(flags));
    }
}
