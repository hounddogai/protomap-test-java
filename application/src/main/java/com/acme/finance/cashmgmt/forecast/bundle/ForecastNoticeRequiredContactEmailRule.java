package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record ForecastNoticeRequiredContactEmailRule(String message) implements ForecastNoticeRule {
    @Override
    public List<String> check(ForecastNotice item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
