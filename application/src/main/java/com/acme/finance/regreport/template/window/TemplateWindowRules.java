package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public final class TemplateWindowRules {
    private TemplateWindowRules() {}

    public static TemplateWindowValidator defaultTemplateWindowValidator() {
        return new TemplateWindowValidator(
                new ArrayList<>(List.of(
                        new TemplateWindowCodePrefixRule("ACM"),
                        new TemplateWindowExposureRangeRule(6.9, 3649.0),
                        new TemplateWindowActiveGuardRule(2.9),
                        new TemplateWindowRequiredCodeRule("template window needs a value"),
                        new TemplateWindowAllowedPhoneRule(new ArrayList<>(List.of("weighted"))),
                        new TemplateWindowLabelLengthRule(32))));
    }
}
