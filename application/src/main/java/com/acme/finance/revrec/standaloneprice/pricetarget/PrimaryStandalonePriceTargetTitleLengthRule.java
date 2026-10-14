package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceTargetTitleLengthRule(int maxLength) implements PrimaryStandalonePriceTargetRule {
    @Override
    public List<String> check(PrimaryStandalonePriceTarget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
