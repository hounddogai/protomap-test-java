package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ManualStandalonePriceRuleRequiredTitleRule(String message) implements ManualStandalonePriceRuleRule {
    @Override
    public List<String> check(ManualStandalonePriceRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
