package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive submission drafts. Empty fields match all. */
public record AdaptiveSubmissionDraftQuery(String name, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSubmissionDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveSubmissionDraft> apply(List<AdaptiveSubmissionDraft> items) {
        List<AdaptiveSubmissionDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
