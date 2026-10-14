package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanClaimRequiredChannelRule(String message) implements HeadcountPlanClaimRule {
    @Override
    public List<String> check(HeadcountPlanClaim item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
