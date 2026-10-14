package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled filing profiles. Empty fields match all. */
public record ScheduledFilingProfileQuery(String unit, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledFilingProfile item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<ScheduledFilingProfile> apply(List<ScheduledFilingProfile> items) {
        List<ScheduledFilingProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
