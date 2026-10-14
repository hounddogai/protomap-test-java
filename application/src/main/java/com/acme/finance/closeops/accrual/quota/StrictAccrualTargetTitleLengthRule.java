package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualTargetTitleLengthRule(int maxLength) implements StrictAccrualTargetRule {
    @Override
    public List<String> check(StrictAccrualTarget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
