package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavDraftCodeLengthRule(int maxLength) implements NavDraftRule {
    @Override
    public List<String> check(NavDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
