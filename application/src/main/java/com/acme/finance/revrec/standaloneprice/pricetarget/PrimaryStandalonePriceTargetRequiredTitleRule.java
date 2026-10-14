package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceTargetRequiredTitleRule(
        String message) implements PrimaryStandalonePriceTargetRule {
    @Override
    public List<String> check(PrimaryStandalonePriceTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
