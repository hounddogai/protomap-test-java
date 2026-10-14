package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingBundleChannelLengthRule(int maxLength) implements WeightedWithholdingBundleRule {
    @Override
    public List<String> check(WeightedWithholdingBundle item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
