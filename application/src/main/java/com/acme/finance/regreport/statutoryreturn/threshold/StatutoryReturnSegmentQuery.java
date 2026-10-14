package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return segments. Empty fields match all. */
public record StatutoryReturnSegmentQuery(String title, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnSegment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<StatutoryReturnSegment> apply(List<StatutoryReturnSegment> items) {
        List<StatutoryReturnSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
