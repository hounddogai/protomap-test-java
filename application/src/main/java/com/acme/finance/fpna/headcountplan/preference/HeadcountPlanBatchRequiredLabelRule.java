package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBatchRequiredLabelRule(String message) implements HeadcountPlanBatchRule {
    @Override
    public List<String> check(HeadcountPlanBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
