package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive submission thresholds. Empty fields match all. */
public record AdaptiveSubmissionThresholdQuery(String name, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSubmissionThreshold item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<AdaptiveSubmissionThreshold> apply(List<AdaptiveSubmissionThreshold> items) {
        List<AdaptiveSubmissionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
