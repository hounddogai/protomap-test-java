package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallDraftRequiredCodeRule(String message) implements DefaultCapitalCallDraftRule {
    @Override
    public List<String> check(DefaultCapitalCallDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
