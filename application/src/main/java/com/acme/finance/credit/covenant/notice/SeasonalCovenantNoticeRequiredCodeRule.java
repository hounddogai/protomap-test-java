package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCovenantNoticeRequiredCodeRule(String message) implements SeasonalCovenantNoticeRule {
    @Override
    public List<String> check(SeasonalCovenantNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
