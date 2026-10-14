package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects deferral digests. Empty fields match all. */
public record DeferralDigestQuery(String country, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(DeferralDigest item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DeferralDigest> apply(List<DeferralDigest> items) {
        List<DeferralDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
