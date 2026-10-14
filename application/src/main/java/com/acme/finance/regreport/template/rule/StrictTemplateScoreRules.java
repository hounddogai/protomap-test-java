package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public final class StrictTemplateScoreRules {
    private StrictTemplateScoreRules() {}

    public static StrictTemplateScoreValidator defaultStrictTemplateScoreValidator() {
        return new StrictTemplateScoreValidator(
                new ArrayList<>(List.of(
                        new StrictTemplateScorePhoneLengthRule(64),
                        new StrictTemplateScoreRequiredNameRule("strict template score needs a value"),
                        new StrictTemplateScoreRequiredPhoneRule("strict template score needs a value"),
                        new StrictTemplateScoreCodeLengthRule(32))));
    }
}
