package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientContractVarianceWorkflows {
    private LenientContractVarianceWorkflows() {}

    public static LenientContractVarianceDesk newLenientContractVarianceDesk(LenientContractVarianceStore store, Clock clock) {
        return new LenientContractVarianceDesk(
                store,
                LenientContractVarianceRules.defaultLenientContractVarianceValidator(),
                clock,
                new ArrayList<>(),
                LenientContractVarianceEngines.defaultLenientContractVarianceEngine());
    }
}
