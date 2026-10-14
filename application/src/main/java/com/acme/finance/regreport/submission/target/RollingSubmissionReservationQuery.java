package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling submission reservations. Empty fields match all. */
public record RollingSubmissionReservationQuery(
        String channel,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(RollingSubmissionReservation item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingSubmissionReservation> apply(List<RollingSubmissionReservation> items) {
        List<RollingSubmissionReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
