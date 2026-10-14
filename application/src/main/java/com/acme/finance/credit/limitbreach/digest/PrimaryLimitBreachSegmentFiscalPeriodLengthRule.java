package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachSegmentFiscalPeriodLengthRule(int maxLength) implements PrimaryLimitBreachSegmentRule {
    @Override
    public List<String> check(PrimaryLimitBreachSegment item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
