package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualNoticeSourceLengthRule(int maxLength) implements AccrualNoticeRule {
    @Override
    public List<String> check(AccrualNotice item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
