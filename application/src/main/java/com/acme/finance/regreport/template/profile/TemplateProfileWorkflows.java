package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateProfileWorkflows {
    private TemplateProfileWorkflows() {}

    public static TemplateProfileDesk newTemplateProfileDesk(TemplateProfileStore store, Clock clock) {
        return new TemplateProfileDesk(
                store,
                TemplateProfileRules.defaultTemplateProfileValidator(),
                clock,
                new ArrayList<>(),
                TemplateProfileEngines.defaultTemplateProfileEngine());
    }
}
