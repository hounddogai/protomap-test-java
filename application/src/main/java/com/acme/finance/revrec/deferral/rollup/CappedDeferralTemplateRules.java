package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralTemplateRules {
    private CappedDeferralTemplateRules() {}

    public static CappedDeferralTemplateValidator defaultCappedDeferralTemplateValidator() {
        return new CappedDeferralTemplateValidator(
                new ArrayList<>(List.of(
                        new CappedDeferralTemplateCodePrefixRule("ACM"),
                        new CappedDeferralTemplateRequiredCodeRule("capped deferral template needs an entry"),
                        new CappedDeferralTemplateRequiredSummaryRule("capped deferral template needs an entry"),
                        new CappedDeferralTemplateApprovalLimitRangeRule(4.0, 1527.1),
                        new CappedDeferralTemplateRequiredEntityCodeRule("capped deferral template needs a value"),
                        new CappedDeferralTemplateAttemptsRangeRule(32, 3600))));
    }
}
