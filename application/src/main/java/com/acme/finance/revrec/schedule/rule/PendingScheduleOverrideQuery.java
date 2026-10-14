package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending schedule overrides. Empty fields match all. */
public record PendingScheduleOverrideQuery(String source, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PendingScheduleOverride item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<PendingScheduleOverride> apply(List<PendingScheduleOverride> items) {
        List<PendingScheduleOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
