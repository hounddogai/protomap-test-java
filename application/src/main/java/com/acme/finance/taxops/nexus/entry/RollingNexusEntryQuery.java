package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling nexus entries. Empty fields match all. */
public record RollingNexusEntryQuery(String label, double minBudget, List<String> statuses, int limit) {
    public boolean matches(RollingNexusEntry item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingNexusEntry> apply(List<RollingNexusEntry> items) {
        List<RollingNexusEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
