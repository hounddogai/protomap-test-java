package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CreditLineSummaryLocaleLengthRule(int maxLength) implements CreditLineSummaryRule {
    @Override
    public List<String> check(CreditLineSummary item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
