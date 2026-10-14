package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanClaimRequiredContactEmailRule(
        String message) implements DefaultHeadcountPlanClaimRule {
    @Override
    public List<String> check(DefaultHeadcountPlanClaim item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
