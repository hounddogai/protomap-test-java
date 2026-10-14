package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal elimination quotas. Empty fields match all. */
public record SeasonalEliminationQuotaQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(SeasonalEliminationQuota item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalEliminationQuota> apply(List<SeasonalEliminationQuota> items) {
        List<SeasonalEliminationQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
