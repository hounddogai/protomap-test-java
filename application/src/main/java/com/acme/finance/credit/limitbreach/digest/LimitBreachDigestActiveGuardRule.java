package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachDigestActiveGuardRule(int limit) implements LimitBreachDigestRule {
    @Override
    public List<String> check(LimitBreachDigest item) {
        if (item.isActive() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while active", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
