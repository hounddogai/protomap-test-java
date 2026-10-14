package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record CashPositionMappingOwnerIdLengthRule(int maxLength) implements CashPositionMappingRule {
    @Override
    public List<String> check(CashPositionMapping item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
