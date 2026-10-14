package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingNoticeRequiredSegmentRule(String message) implements ManualBillingNoticeRule {
    @Override
    public List<String> check(ManualBillingNotice item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
