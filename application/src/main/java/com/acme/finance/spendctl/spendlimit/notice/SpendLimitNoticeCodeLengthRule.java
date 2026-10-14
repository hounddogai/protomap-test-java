package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitNoticeCodeLengthRule(int maxLength) implements SpendLimitNoticeRule {
    @Override
    public List<String> check(SpendLimitNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
