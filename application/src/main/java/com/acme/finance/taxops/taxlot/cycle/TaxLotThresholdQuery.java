package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax lot thresholds. Empty fields match all. */
public record TaxLotThresholdQuery(String label, int minPriority, List<String> statuses, int limit) {
    public boolean matches(TaxLotThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxLotThreshold> apply(List<TaxLotThreshold> items) {
        List<TaxLotThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
