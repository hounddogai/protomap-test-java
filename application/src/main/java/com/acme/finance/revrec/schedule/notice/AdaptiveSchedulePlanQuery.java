package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive schedule plans. Empty fields match all. */
public record AdaptiveSchedulePlanQuery(String segment, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSchedulePlan item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveSchedulePlan> apply(List<AdaptiveSchedulePlan> items) {
        List<AdaptiveSchedulePlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
