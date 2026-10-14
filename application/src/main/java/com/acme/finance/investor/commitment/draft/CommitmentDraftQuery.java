package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects commitment drafts. Empty fields match all. */
public record CommitmentDraftQuery(String region, int minSequence, List<String> statuses, int limit) {
    public boolean matches(CommitmentDraft item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CommitmentDraft> apply(List<CommitmentDraft> items) {
        List<CommitmentDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
