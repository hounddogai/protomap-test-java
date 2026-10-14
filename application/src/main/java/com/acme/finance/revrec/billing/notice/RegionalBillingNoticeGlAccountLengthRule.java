package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingNoticeGlAccountLengthRule(int maxLength) implements RegionalBillingNoticeRule {
    @Override
    public List<String> check(RegionalBillingNotice item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
