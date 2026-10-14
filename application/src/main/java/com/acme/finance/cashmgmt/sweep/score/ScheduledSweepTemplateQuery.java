package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled sweep templates. Empty fields match all. */
public record ScheduledSweepTemplateQuery(String region, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ScheduledSweepTemplate item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<ScheduledSweepTemplate> apply(List<ScheduledSweepTemplate> items) {
        List<ScheduledSweepTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
