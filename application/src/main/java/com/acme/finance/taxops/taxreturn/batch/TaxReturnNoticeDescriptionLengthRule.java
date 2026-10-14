package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnNoticeDescriptionLengthRule(int maxLength) implements TaxReturnNoticeRule {
    @Override
    public List<String> check(TaxReturnNotice item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
