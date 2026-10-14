package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public record PoolPolicyExternalRefLengthRule(int maxLength) implements PoolPolicyRule {
    @Override
    public List<String> check(PoolPolicy item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
