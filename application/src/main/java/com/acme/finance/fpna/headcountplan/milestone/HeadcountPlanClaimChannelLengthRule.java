package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanClaimChannelLengthRule(int maxLength) implements HeadcountPlanClaimRule {
    @Override
    public List<String> check(HeadcountPlanClaim item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
