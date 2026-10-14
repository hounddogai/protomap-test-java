package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects submission segments. Empty fields match all. */
public record SubmissionSegmentQuery(String channel, double minAmount, List<String> statuses, int limit) {
    public boolean matches(SubmissionSegment item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SubmissionSegment> apply(List<SubmissionSegment> items) {
        List<SubmissionSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
