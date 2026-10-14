package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallNoticeCodeLengthRule(int maxLength) implements DefaultCapitalCallNoticeRule {
    @Override
    public List<String> check(DefaultCapitalCallNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
