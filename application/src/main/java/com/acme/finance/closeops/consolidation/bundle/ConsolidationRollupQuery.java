package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects consolidation rollups. Empty fields match all. */
public record ConsolidationRollupQuery(String locale, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(ConsolidationRollup item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ConsolidationRollup> apply(List<ConsolidationRollup> items) {
        List<ConsolidationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
