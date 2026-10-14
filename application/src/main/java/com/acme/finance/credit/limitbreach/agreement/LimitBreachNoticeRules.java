package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachNoticeRules {
    private LimitBreachNoticeRules() {}

    public static LimitBreachNoticeValidator defaultLimitBreachNoticeValidator() {
        return new LimitBreachNoticeValidator(
                new ArrayList<>(List.of(
                        new LimitBreachNoticeRequiredCodeRule("limit breach notice needs a value"),
                        new LimitBreachNoticeLabelLengthRule(16),
                        new LimitBreachNoticeCodeLengthRule(3600),
                        new LimitBreachNoticePriorityRangeRule(32, 86400),
                        new LimitBreachNoticeChecksumLengthRule(255))));
    }
}
