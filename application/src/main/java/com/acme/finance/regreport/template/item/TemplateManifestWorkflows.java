package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateManifestWorkflows {
    private TemplateManifestWorkflows() {}

    public static TemplateManifestWorkflow newTemplateManifestWorkflow(TemplateManifestStore store, Clock clock) {
        return new TemplateManifestWorkflow(
                store,
                TemplateManifestRules.defaultTemplateManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
