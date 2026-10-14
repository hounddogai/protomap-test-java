package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanDraftRequiredTitleRule(String message) implements FallbackHeadcountPlanDraftRule {
    @Override
    public List<String> check(FallbackHeadcountPlanDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
