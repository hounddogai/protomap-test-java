package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional schedule checkpoints. Empty fields match all. */
public record RegionalScheduleCheckpointQuery(String segment, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(RegionalScheduleCheckpoint item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalScheduleCheckpoint> apply(List<RegionalScheduleCheckpoint> items) {
        List<RegionalScheduleCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
