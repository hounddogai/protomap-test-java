package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record ForecastNoticeRequiredCodeRule(String message) implements ForecastNoticeRule {
    @Override
    public List<String> check(ForecastNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
