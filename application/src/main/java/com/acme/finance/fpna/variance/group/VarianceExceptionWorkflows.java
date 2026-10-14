package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceExceptionWorkflows {
    private VarianceExceptionWorkflows() {}

    public static VarianceExceptionDesk newVarianceExceptionDesk(VarianceExceptionStore store, Clock clock, Registry flags) {
        return new VarianceExceptionDesk(
                store,
                VarianceExceptionRules.defaultVarianceExceptionValidator(),
                clock,
                new ArrayList<>(),
                VarianceExceptionEngines.defaultVarianceExceptionEngine(flags));
    }
}
