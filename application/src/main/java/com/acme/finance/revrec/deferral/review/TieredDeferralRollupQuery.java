package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered deferral rollups. Empty fields match all. */
public record TieredDeferralRollupQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(TieredDeferralRollup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredDeferralRollup> apply(List<TieredDeferralRollup> items) {
        List<TieredDeferralRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
