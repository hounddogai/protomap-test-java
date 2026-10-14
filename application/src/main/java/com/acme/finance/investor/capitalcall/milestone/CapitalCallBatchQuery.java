package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capital call batches. Empty fields match all. */
public record CapitalCallBatchQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(CapitalCallBatch item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CapitalCallBatch> apply(List<CapitalCallBatch> items) {
        List<CapitalCallBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
