package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAccrualScoreRules {
    private AdaptiveAccrualScoreRules() {}

    public static AdaptiveAccrualScoreValidator defaultAdaptiveAccrualScoreValidator() {
        return new AdaptiveAccrualScoreValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAccrualScoreWindowDaysRangeRule(32, 255),
                        new AdaptiveAccrualScoreRequiredFiscalPeriodRule("adaptive accrual score needs this field"),
                        new AdaptiveAccrualScoreRequiredNameRule("adaptive accrual score needs a value"),
                        new AdaptiveAccrualScoreAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new AdaptiveAccrualScoreCodePrefixRule("ACM"),
                        new AdaptiveAccrualScoreFiscalPeriodLengthRule(16))));
    }
}
