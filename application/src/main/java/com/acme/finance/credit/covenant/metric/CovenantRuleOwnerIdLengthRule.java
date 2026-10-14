package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantRuleOwnerIdLengthRule(int maxLength) implements CovenantRuleRule {
    @Override
    public List<String> check(CovenantRule item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
