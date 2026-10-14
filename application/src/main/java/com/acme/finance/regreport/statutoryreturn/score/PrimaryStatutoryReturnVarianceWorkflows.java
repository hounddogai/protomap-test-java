package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryStatutoryReturnVarianceWorkflows {
    private PrimaryStatutoryReturnVarianceWorkflows() {}

    public static PrimaryStatutoryReturnVarianceWorkflow newPrimaryStatutoryReturnVarianceWorkflow(PrimaryStatutoryReturnVarianceStore store, Clock clock, Registry flags) {
        return new PrimaryStatutoryReturnVarianceWorkflow(
                store,
                PrimaryStatutoryReturnVarianceRules.defaultPrimaryStatutoryReturnVarianceValidator(),
                clock,
                new ArrayList<>(),
                PrimaryStatutoryReturnVarianceEngines.defaultPrimaryStatutoryReturnVarianceEngine(flags));
    }
}
