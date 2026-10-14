package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanItemRequiredTitleRule(String message) implements HeadcountPlanItemRule {
    @Override
    public List<String> check(HeadcountPlanItem item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
