package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupRequiredCodeRule(String message) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
