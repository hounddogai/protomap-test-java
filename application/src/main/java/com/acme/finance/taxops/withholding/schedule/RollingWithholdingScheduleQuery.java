package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling withholding schedules. Empty fields match all. */
public record RollingWithholdingScheduleQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(RollingWithholdingSchedule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingWithholdingSchedule> apply(List<RollingWithholdingSchedule> items) {
        List<RollingWithholdingSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
