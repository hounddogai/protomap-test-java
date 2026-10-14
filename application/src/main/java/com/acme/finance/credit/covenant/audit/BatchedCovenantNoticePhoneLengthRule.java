package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantNoticePhoneLengthRule(int maxLength) implements BatchedCovenantNoticeRule {
    @Override
    public List<String> check(BatchedCovenantNotice item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
