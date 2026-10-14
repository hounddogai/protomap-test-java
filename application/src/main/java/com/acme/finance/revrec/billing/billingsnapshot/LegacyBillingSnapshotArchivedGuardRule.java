package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyBillingSnapshotArchivedGuardRule(int limit) implements LegacyBillingSnapshotRule {
    @Override
    public List<String> check(LegacyBillingSnapshot item) {
        if (item.isArchived() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while archived", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
