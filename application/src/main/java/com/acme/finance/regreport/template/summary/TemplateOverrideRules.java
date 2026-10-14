package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public final class TemplateOverrideRules {
    private TemplateOverrideRules() {}

    public static TemplateOverrideValidator defaultTemplateOverrideValidator() {
        return new TemplateOverrideValidator(
                new ArrayList<>(List.of(
                        new TemplateOverrideLabelLengthRule(1000),
                        new TemplateOverrideDurationMinutesRangeRule(120, 3600),
                        new TemplateOverrideAllowedCodeRule(new ArrayList<>(List.of("tiered", "adaptive", "global"))))));
    }
}
