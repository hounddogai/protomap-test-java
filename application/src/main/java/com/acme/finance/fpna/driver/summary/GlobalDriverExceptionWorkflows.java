package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalDriverExceptionWorkflows {
    private GlobalDriverExceptionWorkflows() {}

    public static GlobalDriverExceptionService newGlobalDriverExceptionService(GlobalDriverExceptionStore store, Clock clock, Registry flags) {
        return new GlobalDriverExceptionService(
                store,
                GlobalDriverExceptionRules.defaultGlobalDriverExceptionValidator(),
                clock,
                new ArrayList<>(),
                GlobalDriverExceptionEngines.defaultGlobalDriverExceptionEngine(flags));
    }
}
