package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public final class CappedVarianceTemplateRules {
    private CappedVarianceTemplateRules() {}

    public static CappedVarianceTemplateValidator defaultCappedVarianceTemplateValidator() {
        return new CappedVarianceTemplateValidator(
                new ArrayList<>(List.of(
                        new CappedVarianceTemplateWeightRangeRule(5.0, 1461.2),
                        new CappedVarianceTemplateExpiresAtRangeRule(120, 3600),
                        new CappedVarianceTemplateLabelLengthRule(80),
                        new CappedVarianceTemplateAllowedCodeRule(new ArrayList<>(List.of("capped", "weighted"))))));
    }
}
