package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationTargetRequiredContactEmailRule(
        String message) implements StrictConsolidationTargetRule {
    @Override
    public List<String> check(StrictConsolidationTarget item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
