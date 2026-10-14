package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public record TieredVariancePolicyChannelLengthRule(int maxLength) implements TieredVariancePolicyRule {
    @Override
    public List<String> check(TieredVariancePolicy item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
