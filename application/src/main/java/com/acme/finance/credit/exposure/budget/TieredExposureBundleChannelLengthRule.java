package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureBundleChannelLengthRule(int maxLength) implements TieredExposureBundleRule {
    @Override
    public List<String> check(TieredExposureBundle item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
