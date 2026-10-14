package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record StrictConsolidationRuleArchivedGuardRule(int limit) implements StrictConsolidationRuleRule {
    @Override
    public List<String> check(StrictConsolidationRule item) {
        if (item.isArchived() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while archived", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
