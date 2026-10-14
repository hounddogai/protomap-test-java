package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseNoticeArchivedGuardRule(int limit) implements BatchedLeaseNoticeRule {
    @Override
    public List<String> check(BatchedLeaseNotice item) {
        if (item.isArchived() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while archived", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
