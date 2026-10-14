package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPolicyRequiredCodeRule(String message) implements HeadcountPlanPolicyRule {
    @Override
    public List<String> check(HeadcountPlanPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
