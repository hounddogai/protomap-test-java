package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public final class RollingHeadcountPlanTemplateRules {
    private RollingHeadcountPlanTemplateRules() {}

    public static RollingHeadcountPlanTemplateValidator defaultRollingHeadcountPlanTemplateValidator() {
        return new RollingHeadcountPlanTemplateValidator(
                new ArrayList<>(List.of(
                        new RollingHeadcountPlanTemplateQuantityRangeRule(64, 255),
                        new RollingHeadcountPlanTemplateCodePrefixRule("OPS"),
                        new RollingHeadcountPlanTemplateCodeLengthRule(80),
                        new RollingHeadcountPlanTemplateTimezoneLengthRule(80),
                        new RollingHeadcountPlanTemplateBookingDateRangeRule(255, 86400))));
    }
}
