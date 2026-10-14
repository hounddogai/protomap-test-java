package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallDraftContactEmailLengthRule(int maxLength) implements DefaultCapitalCallDraftRule {
    @Override
    public List<String> check(DefaultCapitalCallDraft item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
