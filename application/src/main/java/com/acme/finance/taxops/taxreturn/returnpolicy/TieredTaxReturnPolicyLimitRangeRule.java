package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxReturnPolicyLimitRangeRule(int min, int max) implements TieredTaxReturnPolicyRule {
    @Override
    public List<String> check(TieredTaxReturnPolicy item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
