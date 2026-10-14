package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanBatchRequiredLabelRule(String message) implements AdaptiveHeadcountPlanBatchRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
