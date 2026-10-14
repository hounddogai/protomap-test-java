package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped filing batches. Empty fields match all. */
public record CappedFilingBatchQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(CappedFilingBatch item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<CappedFilingBatch> apply(List<CappedFilingBatch> items) {
        List<CappedFilingBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
