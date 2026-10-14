package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionItemRequiredLedgerCodeRule(String message) implements PendingPlanVersionItemRule {
    @Override
    public List<String> check(PendingPlanVersionItem item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
