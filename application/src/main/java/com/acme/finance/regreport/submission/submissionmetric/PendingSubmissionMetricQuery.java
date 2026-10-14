package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending submission metrics. Empty fields match all. */
public record PendingSubmissionMetricQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(PendingSubmissionMetric item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingSubmissionMetric> apply(List<PendingSubmissionMetric> items) {
        List<PendingSubmissionMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
