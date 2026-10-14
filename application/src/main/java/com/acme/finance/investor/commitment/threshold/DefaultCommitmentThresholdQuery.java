package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default commitment thresholds. Empty fields match all. */
public record DefaultCommitmentThresholdQuery(String title, int minRevision, List<String> statuses, int limit) {
    public boolean matches(DefaultCommitmentThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultCommitmentThreshold> apply(List<DefaultCommitmentThreshold> items) {
        List<DefaultCommitmentThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
