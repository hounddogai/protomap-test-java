package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxLotProfileTitleLengthRule(int maxLength) implements TaxLotProfileRule {
    @Override
    public List<String> check(TaxLotProfile item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
