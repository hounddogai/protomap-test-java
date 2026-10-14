package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public record BillingGroupRequiredCodeRule(String message) implements BillingGroupRule {
    @Override
    public List<String> check(BillingGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
