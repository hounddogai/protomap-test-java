package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionLedgerPinnedGuardRule(int limit) implements StrictPlanVersionLedgerRule {
    @Override
    public List<String> check(StrictPlanVersionLedger item) {
        if (item.isPinned() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while pinned", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
