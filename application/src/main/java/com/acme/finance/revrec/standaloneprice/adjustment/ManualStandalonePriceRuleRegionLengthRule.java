package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ManualStandalonePriceRuleRegionLengthRule(int maxLength) implements ManualStandalonePriceRuleRule {
    @Override
    public List<String> check(ManualStandalonePriceRule item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
