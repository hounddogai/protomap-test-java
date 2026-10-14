package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnRecordTitleLengthRule(int maxLength) implements PendingTaxReturnRecordRule {
    @Override
    public List<String> check(PendingTaxReturnRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
