package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineTierRequiredNotesRule(String message) implements CreditLineTierRule {
    @Override
    public List<String> check(CreditLineTier item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
