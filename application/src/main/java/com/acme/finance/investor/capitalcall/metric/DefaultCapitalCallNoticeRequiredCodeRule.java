package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallNoticeRequiredCodeRule(String message) implements DefaultCapitalCallNoticeRule {
    @Override
    public List<String> check(DefaultCapitalCallNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
