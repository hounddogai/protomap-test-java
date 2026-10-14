package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallNoticeRequiredLabelRule(String message) implements CapitalCallNoticeRule {
    @Override
    public List<String> check(CapitalCallNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
