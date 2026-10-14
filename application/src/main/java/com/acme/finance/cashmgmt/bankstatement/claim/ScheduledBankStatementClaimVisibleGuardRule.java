package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBankStatementClaimVisibleGuardRule(int limit) implements ScheduledBankStatementClaimRule {
    @Override
    public List<String> check(ScheduledBankStatementClaim item) {
        if (item.isVisible() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while visible", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
