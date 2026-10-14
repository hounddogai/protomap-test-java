package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCovenantBaselineChannelLengthRule(int maxLength) implements AdaptiveCovenantBaselineRule {
    @Override
    public List<String> check(AdaptiveCovenantBaseline item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
