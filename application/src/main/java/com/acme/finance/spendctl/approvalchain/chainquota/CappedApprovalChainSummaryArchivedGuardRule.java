package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainSummaryArchivedGuardRule(int limit) implements CappedApprovalChainSummaryRule {
    @Override
    public List<String> check(CappedApprovalChainSummary item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
