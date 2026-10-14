package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPolicyOwnerIdLengthRule(int maxLength) implements WithholdingPolicyRule {
    @Override
    public List<String> check(WithholdingPolicy item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
