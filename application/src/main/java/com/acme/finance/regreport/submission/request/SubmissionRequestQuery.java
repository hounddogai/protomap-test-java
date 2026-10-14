package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects submission requests. Empty fields match all. */
public record SubmissionRequestQuery(String title, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(SubmissionRequest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SubmissionRequest> apply(List<SubmissionRequest> items) {
        List<SubmissionRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
