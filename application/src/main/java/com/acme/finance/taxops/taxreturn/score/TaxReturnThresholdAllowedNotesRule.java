package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnThresholdAllowedNotesRule(List<String> allowed) implements TaxReturnThresholdRule {
    @Override
    public List<String> check(TaxReturnThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is out of range", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
