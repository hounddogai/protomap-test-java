package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallDraftCodeLengthRule(int maxLength) implements CapitalCallDraftRule {
    @Override
    public List<String> check(CapitalCallDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
