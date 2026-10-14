package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationGroupAllowedLocaleRule(
        List<String> allowed) implements ScheduledReconciliationGroupRule {
    @Override
    public List<String> check(ScheduledReconciliationGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is expired", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
