package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitNoticeNameLengthRule(int maxLength) implements SpendLimitNoticeRule {
    @Override
    public List<String> check(SpendLimitNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
