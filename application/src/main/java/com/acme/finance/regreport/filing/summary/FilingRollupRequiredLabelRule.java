package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingRollupRequiredLabelRule(String message) implements FilingRollupRule {
    @Override
    public List<String> check(FilingRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
