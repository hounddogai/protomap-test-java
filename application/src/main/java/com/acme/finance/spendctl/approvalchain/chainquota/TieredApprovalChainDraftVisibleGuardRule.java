package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainDraftVisibleGuardRule(double limit) implements TieredApprovalChainDraftRule {
    @Override
    public List<String> check(TieredApprovalChainDraft item) {
        if (item.isVisible() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while visible", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
