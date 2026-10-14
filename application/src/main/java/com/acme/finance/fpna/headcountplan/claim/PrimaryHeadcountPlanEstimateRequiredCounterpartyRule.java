package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanEstimateRequiredCounterpartyRule(
        String message) implements PrimaryHeadcountPlanEstimateRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanEstimate item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
