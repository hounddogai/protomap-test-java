package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict submission adjustments. Empty fields match all. */
public record StrictSubmissionAdjustmentQuery(String channel, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(StrictSubmissionAdjustment item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictSubmissionAdjustment> apply(List<StrictSubmissionAdjustment> items) {
        List<StrictSubmissionAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
