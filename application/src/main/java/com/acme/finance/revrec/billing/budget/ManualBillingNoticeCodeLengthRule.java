package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingNoticeCodeLengthRule(int maxLength) implements ManualBillingNoticeRule {
    @Override
    public List<String> check(ManualBillingNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
