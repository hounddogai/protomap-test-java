package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementNoticeRequiredChannelRule(String message) implements RemeasurementNoticeRule {
    @Override
    public List<String> check(RemeasurementNotice item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
