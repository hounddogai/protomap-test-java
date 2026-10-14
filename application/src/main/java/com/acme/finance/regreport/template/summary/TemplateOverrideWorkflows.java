package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateOverrideWorkflows {
    private TemplateOverrideWorkflows() {}

    public static TemplateOverrideManager newTemplateOverrideManager(TemplateOverrideStore store, Clock clock, Registry flags) {
        return new TemplateOverrideManager(
                store,
                TemplateOverrideRules.defaultTemplateOverrideValidator(),
                clock,
                new ArrayList<>(),
                TemplateOverrideEngines.defaultTemplateOverrideEngine(flags));
    }
}
