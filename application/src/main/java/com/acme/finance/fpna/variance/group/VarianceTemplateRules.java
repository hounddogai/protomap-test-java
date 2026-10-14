package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public final class VarianceTemplateRules {
    private VarianceTemplateRules() {}

    public static VarianceTemplateValidator defaultVarianceTemplateValidator() {
        return new VarianceTemplateValidator(
                new ArrayList<>(List.of(
                        new VarianceTemplateFxRateRangeRule(7.8, 578.5),
                        new VarianceTemplateCodePrefixRule("OPS"),
                        new VarianceTemplateTitleLengthRule(80),
                        new VarianceTemplateValueDateRangeRule(3600, 86400))));
    }
}
