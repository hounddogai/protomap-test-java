package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TemplateMilestoneRules {
    private TemplateMilestoneRules() {}

    public static TemplateMilestoneValidator defaultTemplateMilestoneValidator() {
        return new TemplateMilestoneValidator(
                new ArrayList<>(List.of(
                        new TemplateMilestoneCodeLengthRule(120),
                        new TemplateMilestoneTitleLengthRule(32),
                        new TemplateMilestoneRequiredTimezoneRule("template milestone needs an entry"),
                        new TemplateMilestoneRetriesRangeRule(16, 86400),
                        new TemplateMilestoneRequiredCodeRule("template milestone needs a value"),
                        new TemplateMilestoneChecksumLengthRule(16))));
    }
}
