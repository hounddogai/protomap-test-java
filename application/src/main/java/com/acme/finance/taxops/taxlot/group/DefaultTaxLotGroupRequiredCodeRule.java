package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotGroupRequiredCodeRule(String message) implements DefaultTaxLotGroupRule {
    @Override
    public List<String> check(DefaultTaxLotGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
