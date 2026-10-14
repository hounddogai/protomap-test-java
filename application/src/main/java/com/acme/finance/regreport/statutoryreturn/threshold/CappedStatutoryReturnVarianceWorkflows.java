package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedStatutoryReturnVarianceWorkflows {
    private CappedStatutoryReturnVarianceWorkflows() {}

    public static CappedStatutoryReturnVarianceService newCappedStatutoryReturnVarianceService(CappedStatutoryReturnVarianceStore store, Clock clock, Registry flags) {
        return new CappedStatutoryReturnVarianceService(
                store,
                CappedStatutoryReturnVarianceRules.defaultCappedStatutoryReturnVarianceValidator(),
                clock,
                new ArrayList<>(),
                CappedStatutoryReturnVarianceEngines.defaultCappedStatutoryReturnVarianceEngine(flags));
    }
}
