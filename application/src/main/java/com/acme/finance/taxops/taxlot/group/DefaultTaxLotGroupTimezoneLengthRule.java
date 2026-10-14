package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotGroupTimezoneLengthRule(int maxLength) implements DefaultTaxLotGroupRule {
    @Override
    public List<String> check(DefaultTaxLotGroup item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
