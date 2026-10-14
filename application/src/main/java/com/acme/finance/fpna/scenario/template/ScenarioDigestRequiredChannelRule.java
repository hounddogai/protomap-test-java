package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioDigestRequiredChannelRule(String message) implements ScenarioDigestRule {
    @Override
    public List<String> check(ScenarioDigest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
