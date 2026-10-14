package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual covenant digests. Empty fields match all. */
public record ManualCovenantDigestQuery(String category, double minCost, List<String> statuses, int limit) {
    public boolean matches(ManualCovenantDigest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualCovenantDigest> apply(List<ManualCovenantDigest> items) {
        List<ManualCovenantDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
