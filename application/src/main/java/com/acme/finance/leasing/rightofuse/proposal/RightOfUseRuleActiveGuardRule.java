package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRuleActiveGuardRule(int limit) implements RightOfUseRuleRule {
    @Override
    public List<String> check(RightOfUseRule item) {
        if (item.isActive() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while active", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
