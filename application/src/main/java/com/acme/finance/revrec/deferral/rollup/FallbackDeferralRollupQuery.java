package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback deferral rollups. Empty fields match all. */
public record FallbackDeferralRollupQuery(String category, int minVersion, List<String> statuses, int limit) {
    public boolean matches(FallbackDeferralRollup item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<FallbackDeferralRollup> apply(List<FallbackDeferralRollup> items) {
        List<FallbackDeferralRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
