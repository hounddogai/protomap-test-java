package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return batches. Empty fields match all. */
public record StatutoryReturnBatchQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnBatch item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnBatch> apply(List<StatutoryReturnBatch> items) {
        List<StatutoryReturnBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
