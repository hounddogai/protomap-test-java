package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseExceptionArchivedGuardRule(int limit) implements ManualLeaseExceptionRule {
    @Override
    public List<String> check(ManualLeaseException item) {
        if (item.isArchived() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while archived", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
