package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class TemplateProfileRules {
    private TemplateProfileRules() {}

    public static TemplateProfileValidator defaultTemplateProfileValidator() {
        return new TemplateProfileValidator(
                new ArrayList<>(List.of(
                        new TemplateProfileVersionRangeRule(80, 1000),
                        new TemplateProfileCodeLengthRule(32),
                        new TemplateProfileLimitRangeRule(80, 1000))));
    }
}
