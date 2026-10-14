package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationNoticeRules {
    private AmortizationNoticeRules() {}

    public static AmortizationNoticeValidator defaultAmortizationNoticeValidator() {
        return new AmortizationNoticeValidator(
                new ArrayList<>(List.of(
                        new AmortizationNoticeApprovalLimitRangeRule(5.6, 2284.4),
                        new AmortizationNoticePhoneLengthRule(80),
                        new AmortizationNoticeCodePrefixRule("ACM"))));
    }
}
