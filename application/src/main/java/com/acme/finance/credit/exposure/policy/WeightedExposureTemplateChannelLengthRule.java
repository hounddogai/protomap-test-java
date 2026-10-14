package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record WeightedExposureTemplateChannelLengthRule(int maxLength) implements WeightedExposureTemplateRule {
    @Override
    public List<String> check(WeightedExposureTemplate item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
