package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanDraftRequiredTitleRule(String message) implements HeadcountPlanDraftRule {
    @Override
    public List<String> check(HeadcountPlanDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
