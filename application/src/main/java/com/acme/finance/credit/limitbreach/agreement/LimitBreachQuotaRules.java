package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachQuotaRules {
    private LimitBreachQuotaRules() {}

    public static LimitBreachQuotaValidator defaultLimitBreachQuotaValidator() {
        return new LimitBreachQuotaValidator(
                new ArrayList<>(List.of(
                        new LimitBreachQuotaSegmentLengthRule(3600),
                        new LimitBreachQuotaRequiredChecksumRule("limit breach quota needs an entry"),
                        new LimitBreachQuotaTitleLengthRule(86400),
                        new LimitBreachQuotaRequiredSegmentRule("limit breach quota needs an entry"),
                        new LimitBreachQuotaCapacityRangeRule(255, 86400))));
    }
}
