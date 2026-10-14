package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateWindowWorkflows {
    private TemplateWindowWorkflows() {}

    public static TemplateWindowWorkflow newTemplateWindowWorkflow(TemplateWindowStore store, Clock clock) {
        return new TemplateWindowWorkflow(
                store,
                TemplateWindowRules.defaultTemplateWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
