package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public final class DeferralTemplateRules {
    private DeferralTemplateRules() {}

    public static DeferralTemplateValidator defaultDeferralTemplateValidator() {
        return new DeferralTemplateValidator(
                new ArrayList<>(List.of(
                        new DeferralTemplateChannelLengthRule(3600),
                        new DeferralTemplateRequiredUnitRule("deferral template needs this field"),
                        new DeferralTemplateRequiredChannelRule("deferral template needs a value"),
                        new DeferralTemplateNameLengthRule(80),
                        new DeferralTemplateMinimumRangeRule(9.4, 458.8))));
    }
}
