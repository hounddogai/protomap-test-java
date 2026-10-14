package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionDraftRequiredLabelRule(String message) implements LegacyPlanVersionDraftRule {
    @Override
    public List<String> check(LegacyPlanVersionDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
