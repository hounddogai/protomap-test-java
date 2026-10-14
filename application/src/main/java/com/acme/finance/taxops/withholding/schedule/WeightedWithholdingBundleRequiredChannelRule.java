package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingBundleRequiredChannelRule(String message) implements WeightedWithholdingBundleRule {
    @Override
    public List<String> check(WeightedWithholdingBundle item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
