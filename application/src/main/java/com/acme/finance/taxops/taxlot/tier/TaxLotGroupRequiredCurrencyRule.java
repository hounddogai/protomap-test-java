package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public record TaxLotGroupRequiredCurrencyRule(String message) implements TaxLotGroupRule {
    @Override
    public List<String> check(TaxLotGroup item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
