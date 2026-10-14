package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict period close batches. Empty fields match all. */
public record StrictPeriodCloseBatchQuery(String source, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(StrictPeriodCloseBatch item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPeriodCloseBatch> apply(List<StrictPeriodCloseBatch> items) {
        List<StrictPeriodCloseBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
