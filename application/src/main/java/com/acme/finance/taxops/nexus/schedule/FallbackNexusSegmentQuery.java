package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback nexus segments. Empty fields match all. */
public record FallbackNexusSegmentQuery(String locale, double minScore, List<String> statuses, int limit) {
    public boolean matches(FallbackNexusSegment item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackNexusSegment> apply(List<FallbackNexusSegment> items) {
        List<FallbackNexusSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
