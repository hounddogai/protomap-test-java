package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback allocation drafts. Empty fields match all. */
public record FallbackAllocationDraftQuery(String title, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(FallbackAllocationDraft item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackAllocationDraft> apply(List<FallbackAllocationDraft> items) {
        List<FallbackAllocationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
