package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachQuotaRequiredSegmentRule(String message) implements LimitBreachQuotaRule {
    @Override
    public List<String> check(LimitBreachQuota item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
