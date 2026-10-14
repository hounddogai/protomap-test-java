package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackNavTemplateWorkflows {
    private FallbackNavTemplateWorkflows() {}

    public static FallbackNavTemplateWorkflow newFallbackNavTemplateWorkflow(FallbackNavTemplateStore store, Clock clock, Registry flags) {
        return new FallbackNavTemplateWorkflow(
                store,
                FallbackNavTemplateRules.defaultFallbackNavTemplateValidator(),
                clock,
                new ArrayList<>(),
                FallbackNavTemplateEngines.defaultFallbackNavTemplateEngine(flags));
    }
}
