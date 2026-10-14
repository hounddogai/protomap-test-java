package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRollupNotesLengthRule(int maxLength) implements CreditLineRollupRule {
    @Override
    public List<String> check(CreditLineRollup item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
