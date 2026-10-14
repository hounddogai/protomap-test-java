package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverRuleOwnerIdLengthRule(int maxLength) implements PendingDriverRuleRule {
    @Override
    public List<String> check(PendingDriverRule item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
