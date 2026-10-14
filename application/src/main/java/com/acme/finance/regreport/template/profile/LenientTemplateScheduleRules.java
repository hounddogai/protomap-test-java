package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class LenientTemplateScheduleRules {
    private LenientTemplateScheduleRules() {}

    public static LenientTemplateScheduleValidator defaultLenientTemplateScheduleValidator() {
        return new LenientTemplateScheduleValidator(
                new ArrayList<>(List.of(
                        new LenientTemplateScheduleTitleLengthRule(86400),
                        new LenientTemplateScheduleTenorDaysRangeRule(16, 1000),
                        new LenientTemplateScheduleCodeLengthRule(3600),
                        new LenientTemplateScheduleAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new LenientTemplateScheduleLabelLengthRule(1000),
                        new LenientTemplateScheduleArchivedGuardRule(16))));
    }
}
