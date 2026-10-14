package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped schedule quotas. Empty fields match all. */
public record CappedScheduleQuotaQuery(String title, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(CappedScheduleQuota item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedScheduleQuota> apply(List<CappedScheduleQuota> items) {
        List<CappedScheduleQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
