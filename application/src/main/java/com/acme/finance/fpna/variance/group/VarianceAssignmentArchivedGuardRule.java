package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceAssignmentArchivedGuardRule(double limit) implements VarianceAssignmentRule {
    @Override
    public List<String> check(VarianceAssignment item) {
        if (item.isArchived() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while archived", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
