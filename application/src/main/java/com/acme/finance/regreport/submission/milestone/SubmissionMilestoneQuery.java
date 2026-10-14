package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects submission milestones. Empty fields match all. */
public record SubmissionMilestoneQuery(String region, int minPriority, List<String> statuses, int limit) {
    public boolean matches(SubmissionMilestone item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SubmissionMilestone> apply(List<SubmissionMilestone> items) {
        List<SubmissionMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
