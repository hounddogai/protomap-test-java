package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceTierNotesLengthRule(int maxLength) implements VarianceTierRule {
    @Override
    public List<String> check(VarianceTier item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
