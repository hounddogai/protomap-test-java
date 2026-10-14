package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending consolidation drafts. Empty fields match all. */
public record PendingConsolidationDraftQuery(String label, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(PendingConsolidationDraft item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingConsolidationDraft> apply(List<PendingConsolidationDraft> items) {
        List<PendingConsolidationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
