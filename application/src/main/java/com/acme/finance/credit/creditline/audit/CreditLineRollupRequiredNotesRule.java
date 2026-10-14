package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRollupRequiredNotesRule(String message) implements CreditLineRollupRule {
    @Override
    public List<String> check(CreditLineRollup item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
