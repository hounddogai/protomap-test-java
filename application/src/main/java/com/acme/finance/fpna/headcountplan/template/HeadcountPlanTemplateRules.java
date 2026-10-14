package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanTemplateRules {
    private HeadcountPlanTemplateRules() {}

    public static HeadcountPlanTemplateValidator defaultHeadcountPlanTemplateValidator() {
        return new HeadcountPlanTemplateValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanTemplateNameLengthRule(64),
                        new HeadcountPlanTemplateAllowedNameRule(new ArrayList<>()),
                        new HeadcountPlanTemplateRequiredDescriptionRule("headcount plan template needs a value"),
                        new HeadcountPlanTemplateCodeLengthRule(120))));
    }
}
