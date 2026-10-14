package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingContractScoreWorkflows {
    private PendingContractScoreWorkflows() {}

    public static PendingContractScoreManager newPendingContractScoreManager(PendingContractScoreStore store, Clock clock, Registry flags) {
        return new PendingContractScoreManager(
                store,
                PendingContractScoreRules.defaultPendingContractScoreValidator(),
                clock,
                new ArrayList<>(),
                PendingContractScoreEngines.defaultPendingContractScoreEngine(flags));
    }
}
