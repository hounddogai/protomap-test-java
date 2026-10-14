package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRightOfUseDraftRules {
    private WeightedRightOfUseDraftRules() {}

    public static WeightedRightOfUseDraftValidator defaultWeightedRightOfUseDraftValidator() {
        return new WeightedRightOfUseDraftValidator(
                new ArrayList<>(List.of(
                        new WeightedRightOfUseDraftAllowedLabelRule(new ArrayList<>()),
                        new WeightedRightOfUseDraftCodeLengthRule(120),
                        new WeightedRightOfUseDraftNotesLengthRule(64),
                        new WeightedRightOfUseDraftArchivedGuardRule(7.8))));
    }
}
