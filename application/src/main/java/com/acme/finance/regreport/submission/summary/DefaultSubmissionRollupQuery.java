package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default submission rollups. Empty fields match all. */
public record DefaultSubmissionRollupQuery(String label, double minMargin, List<String> statuses, int limit) {
    public boolean matches(DefaultSubmissionRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultSubmissionRollup> apply(List<DefaultSubmissionRollup> items) {
        List<DefaultSubmissionRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
