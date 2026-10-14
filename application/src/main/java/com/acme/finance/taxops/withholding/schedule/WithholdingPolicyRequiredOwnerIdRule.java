package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPolicyRequiredOwnerIdRule(String message) implements WithholdingPolicyRule {
    @Override
    public List<String> check(WithholdingPolicy item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
