package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceTargetCodeLengthRule(int maxLength) implements PrimaryStandalonePriceTargetRule {
    @Override
    public List<String> check(PrimaryStandalonePriceTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
