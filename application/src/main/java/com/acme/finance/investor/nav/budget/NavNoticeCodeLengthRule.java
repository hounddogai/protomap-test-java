package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavNoticeCodeLengthRule(int maxLength) implements NavNoticeRule {
    @Override
    public List<String> check(NavNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
