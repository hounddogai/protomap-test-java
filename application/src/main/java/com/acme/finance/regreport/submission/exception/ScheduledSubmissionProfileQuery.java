package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled submission profiles. Empty fields match all. */
public record ScheduledSubmissionProfileQuery(String segment, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ScheduledSubmissionProfile item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledSubmissionProfile> apply(List<ScheduledSubmissionProfile> items) {
        List<ScheduledSubmissionProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
