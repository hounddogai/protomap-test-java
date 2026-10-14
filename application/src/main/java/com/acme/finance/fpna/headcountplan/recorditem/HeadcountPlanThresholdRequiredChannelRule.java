package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanThresholdRequiredChannelRule(String message) implements HeadcountPlanThresholdRule {
    @Override
    public List<String> check(HeadcountPlanThreshold item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
