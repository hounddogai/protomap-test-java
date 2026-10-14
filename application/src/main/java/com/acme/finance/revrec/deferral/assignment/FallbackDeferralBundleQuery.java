package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback deferral bundles. Empty fields match all. */
public record FallbackDeferralBundleQuery(String channel, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(FallbackDeferralBundle item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackDeferralBundle> apply(List<FallbackDeferralBundle> items) {
        List<FallbackDeferralBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
