package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary statutory return batches. Empty fields match all. */
public record PrimaryStatutoryReturnBatchQuery(String locale, double minRatio, List<String> statuses, int limit) {
    public boolean matches(PrimaryStatutoryReturnBatch item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryStatutoryReturnBatch> apply(List<PrimaryStatutoryReturnBatch> items) {
        List<PrimaryStatutoryReturnBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
