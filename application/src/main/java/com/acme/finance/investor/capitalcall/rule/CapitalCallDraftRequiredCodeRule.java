package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallDraftRequiredCodeRule(String message) implements CapitalCallDraftRule {
    @Override
    public List<String> check(CapitalCallDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
