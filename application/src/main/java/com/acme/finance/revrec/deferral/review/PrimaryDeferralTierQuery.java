package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary deferral tiers. Empty fields match all. */
public record PrimaryDeferralTierQuery(String label, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PrimaryDeferralTier item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryDeferralTier> apply(List<PrimaryDeferralTier> items) {
        List<PrimaryDeferralTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
