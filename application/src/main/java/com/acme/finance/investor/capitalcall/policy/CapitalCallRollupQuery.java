package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capital call rollups. Empty fields match all. */
public record CapitalCallRollupQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(CapitalCallRollup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CapitalCallRollup> apply(List<CapitalCallRollup> items) {
        List<CapitalCallRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
