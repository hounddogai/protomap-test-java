package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record CappedSpendLimitReservationTitleLengthRule(int maxLength) implements CappedSpendLimitReservationRule {
    @Override
    public List<String> check(CappedSpendLimitReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
