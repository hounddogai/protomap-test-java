package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive right of use schedules. Empty fields match all. */
public record AdaptiveRightOfUseScheduleQuery(String unit, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(AdaptiveRightOfUseSchedule item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveRightOfUseSchedule> apply(List<AdaptiveRightOfUseSchedule> items) {
        List<AdaptiveRightOfUseSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
