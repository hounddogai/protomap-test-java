package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceWindowCostCenterLengthRule(int maxLength) implements StandalonePriceWindowRule {
    @Override
    public List<String> check(StandalonePriceWindow item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
