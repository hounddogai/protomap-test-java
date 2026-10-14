package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingNoticeSegmentLengthRule(int maxLength) implements ManualBillingNoticeRule {
    @Override
    public List<String> check(ManualBillingNotice item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
