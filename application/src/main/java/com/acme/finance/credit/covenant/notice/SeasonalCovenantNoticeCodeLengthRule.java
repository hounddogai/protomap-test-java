package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCovenantNoticeCodeLengthRule(int maxLength) implements SeasonalCovenantNoticeRule {
    @Override
    public List<String> check(SeasonalCovenantNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
