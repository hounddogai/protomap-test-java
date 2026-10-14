package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPlanVersionDigestRequiredGlAccountRule(String message) implements PrimaryPlanVersionDigestRule {
    @Override
    public List<String> check(PrimaryPlanVersionDigest item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
