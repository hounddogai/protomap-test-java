package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback driver digests. Empty fields match all. */
public record FallbackDriverDigestQuery(String country, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(FallbackDriverDigest item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackDriverDigest> apply(List<FallbackDriverDigest> items) {
        List<FallbackDriverDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
