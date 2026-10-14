package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual covenant tiers. Empty fields match all. */
public record ManualCovenantTierQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ManualCovenantTier item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualCovenantTier> apply(List<ManualCovenantTier> items) {
        List<ManualCovenantTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
