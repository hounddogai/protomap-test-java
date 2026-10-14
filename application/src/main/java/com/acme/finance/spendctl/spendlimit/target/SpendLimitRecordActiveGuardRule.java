package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRecordActiveGuardRule(double limit) implements SpendLimitRecordRule {
    @Override
    public List<String> check(SpendLimitRecord item) {
        if (item.isActive() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while active", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
