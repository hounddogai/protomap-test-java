package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ExposureTemplateRules {
    private ExposureTemplateRules() {}

    public static ExposureTemplateValidator defaultExposureTemplateValidator() {
        return new ExposureTemplateValidator(
                new ArrayList<>(List.of(
                        new ExposureTemplateRequiredCodeRule("exposure template needs this field"),
                        new ExposureTemplateAllowedNameRule(new ArrayList<>(List.of("strict", "manual"))),
                        new ExposureTemplateRequiredNameRule("exposure template needs an entry"))));
    }
}
