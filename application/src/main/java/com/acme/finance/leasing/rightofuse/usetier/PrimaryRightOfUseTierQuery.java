package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary right of use tiers. Empty fields match all. */
public record PrimaryRightOfUseTierQuery(String locale, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(PrimaryRightOfUseTier item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryRightOfUseTier> apply(List<PrimaryRightOfUseTier> items) {
        List<PrimaryRightOfUseTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
