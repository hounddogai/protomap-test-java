package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record AmortizationNoticePhoneLengthRule(int maxLength) implements AmortizationNoticeRule {
    @Override
    public List<String> check(AmortizationNotice item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
