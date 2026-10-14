package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTemplateEstimateRules {
    private DefaultTemplateEstimateRules() {}

    public static DefaultTemplateEstimateValidator defaultDefaultTemplateEstimateValidator() {
        return new DefaultTemplateEstimateValidator(
                new ArrayList<>(List.of(
                        new DefaultTemplateEstimateCodeLengthRule(3600),
                        new DefaultTemplateEstimateAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new DefaultTemplateEstimateSequenceRangeRule(86400, 86400))));
    }
}
