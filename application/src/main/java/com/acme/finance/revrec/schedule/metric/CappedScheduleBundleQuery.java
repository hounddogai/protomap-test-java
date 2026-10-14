package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped schedule bundles. Empty fields match all. */
public record CappedScheduleBundleQuery(String title, int minRevision, List<String> statuses, int limit) {
    public boolean matches(CappedScheduleBundle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedScheduleBundle> apply(List<CappedScheduleBundle> items) {
        List<CappedScheduleBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
