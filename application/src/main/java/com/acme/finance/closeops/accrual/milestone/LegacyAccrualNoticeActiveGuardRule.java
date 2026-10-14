package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualNoticeActiveGuardRule(int limit) implements LegacyAccrualNoticeRule {
    @Override
    public List<String> check(LegacyAccrualNotice item) {
        if (item.isActive() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while active", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
