package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceGroupOwnerIdLengthRule(int maxLength) implements RollingStandalonePriceGroupRule {
    @Override
    public List<String> check(RollingStandalonePriceGroup item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
