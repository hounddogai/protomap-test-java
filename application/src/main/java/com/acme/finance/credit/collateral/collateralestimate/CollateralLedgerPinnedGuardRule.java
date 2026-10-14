package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralLedgerPinnedGuardRule(double limit) implements CollateralLedgerRule {
    @Override
    public List<String> check(CollateralLedger item) {
        if (item.isPinned() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while pinned", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
