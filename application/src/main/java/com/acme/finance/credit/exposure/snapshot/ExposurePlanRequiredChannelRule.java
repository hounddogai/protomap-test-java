package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ExposurePlanRequiredChannelRule(String message) implements ExposurePlanRule {
    @Override
    public List<String> check(ExposurePlan item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
