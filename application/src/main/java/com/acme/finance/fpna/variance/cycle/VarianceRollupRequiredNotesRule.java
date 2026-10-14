package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceRollupRequiredNotesRule(String message) implements VarianceRollupRule {
    @Override
    public List<String> check(VarianceRollup item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
