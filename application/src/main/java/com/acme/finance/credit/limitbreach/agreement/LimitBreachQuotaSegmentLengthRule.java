package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachQuotaSegmentLengthRule(int maxLength) implements LimitBreachQuotaRule {
    @Override
    public List<String> check(LimitBreachQuota item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
