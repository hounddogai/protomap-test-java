package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAssignmentArchivedGuardRule(int limit) implements RollingProvisionAssignmentRule {
    @Override
    public List<String> check(RollingProvisionAssignment item) {
        if (item.isArchived() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while archived", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
