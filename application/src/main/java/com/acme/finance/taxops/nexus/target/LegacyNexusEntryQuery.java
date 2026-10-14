package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy nexus entries. Empty fields match all. */
public record LegacyNexusEntryQuery(String source, double minScore, List<String> statuses, int limit) {
    public boolean matches(LegacyNexusEntry item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyNexusEntry> apply(List<LegacyNexusEntry> items) {
        List<LegacyNexusEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
