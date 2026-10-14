package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanBundleRequiredChannelRule(
        String message) implements FallbackHeadcountPlanBundleRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBundle item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
