package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped sweep templates. Empty fields match all. */
public record CappedSweepTemplateQuery(String title, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(CappedSweepTemplate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedSweepTemplate> apply(List<CappedSweepTemplate> items) {
        List<CappedSweepTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
