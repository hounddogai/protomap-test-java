package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default nexus batches. Empty fields match all. */
public record DefaultNexusBatchQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(DefaultNexusBatch item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultNexusBatch> apply(List<DefaultNexusBatch> items) {
        List<DefaultNexusBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
