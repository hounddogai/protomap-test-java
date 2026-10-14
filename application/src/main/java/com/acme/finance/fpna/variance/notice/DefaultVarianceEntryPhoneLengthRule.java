package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultVarianceEntryPhoneLengthRule(int maxLength) implements DefaultVarianceEntryRule {
    @Override
    public List<String> check(DefaultVarianceEntry item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
