package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralGroupArchivedGuardRule(int limit) implements DeferralGroupRule {
    @Override
    public List<String> check(DeferralGroup item) {
        if (item.isArchived() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while archived", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
