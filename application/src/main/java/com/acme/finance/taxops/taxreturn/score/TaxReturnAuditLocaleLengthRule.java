package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAuditLocaleLengthRule(int maxLength) implements TaxReturnAuditRule {
    @Override
    public List<String> check(TaxReturnAudit item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
