package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUsePlanActiveGuardRule(int limit) implements CappedRightOfUsePlanRule {
    @Override
    public List<String> check(CappedRightOfUsePlan item) {
        if (item.isActive() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while active", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
