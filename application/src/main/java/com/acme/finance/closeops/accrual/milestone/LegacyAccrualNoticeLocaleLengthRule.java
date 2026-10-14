package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualNoticeLocaleLengthRule(int maxLength) implements LegacyAccrualNoticeRule {
    @Override
    public List<String> check(LegacyAccrualNotice item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
