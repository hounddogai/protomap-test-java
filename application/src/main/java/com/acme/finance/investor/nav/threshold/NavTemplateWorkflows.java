package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NavTemplateWorkflows {
    private NavTemplateWorkflows() {}

    public static NavTemplateManager newNavTemplateManager(NavTemplateStore store, Clock clock, Registry flags) {
        return new NavTemplateManager(
                store,
                NavTemplateRules.defaultNavTemplateValidator(),
                clock,
                new ArrayList<>(),
                NavTemplateEngines.defaultNavTemplateEngine(flags));
    }
}
