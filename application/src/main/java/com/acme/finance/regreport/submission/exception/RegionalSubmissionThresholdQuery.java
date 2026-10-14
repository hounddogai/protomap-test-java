package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional submission thresholds. Empty fields match all. */
public record RegionalSubmissionThresholdQuery(String title, double minExposure, List<String> statuses, int limit) {
    public boolean matches(RegionalSubmissionThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalSubmissionThreshold> apply(List<RegionalSubmissionThreshold> items) {
        List<RegionalSubmissionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
