package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRecordCountryLengthRule(int maxLength) implements CreditLineRecordRule {
    @Override
    public List<String> check(CreditLineRecord item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
