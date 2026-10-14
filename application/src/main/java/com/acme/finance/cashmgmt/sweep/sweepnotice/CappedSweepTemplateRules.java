package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public final class CappedSweepTemplateRules {
    private CappedSweepTemplateRules() {}

    public static CappedSweepTemplateValidator defaultCappedSweepTemplateValidator() {
        return new CappedSweepTemplateValidator(
                new ArrayList<>(List.of(
                        new CappedSweepTemplateRequiredExternalRefRule("capped sweep template needs a value"),
                        new CappedSweepTemplateTagsLimitRule(80, new ArrayList<>()),
                        new CappedSweepTemplateAllowedCodeRule(new ArrayList<>(List.of("adaptive", "lenient", "tiered"))),
                        new CappedSweepTemplateCodeLengthRule(32),
                        new CappedSweepTemplateTaxRateRangeRule(2.6, 1131.6),
                        new CappedSweepTemplateExternalRefLengthRule(32))));
    }
}
