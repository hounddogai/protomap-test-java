package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralEntryArchivedGuardRule(int limit) implements LegacyCollateralEntryRule {
    @Override
    public List<String> check(LegacyCollateralEntry item) {
        if (item.isArchived() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while archived", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
