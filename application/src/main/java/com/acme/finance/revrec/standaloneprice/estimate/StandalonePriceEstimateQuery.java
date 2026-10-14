package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price estimates. Empty fields match all. */
public record StandalonePriceEstimateQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StandalonePriceEstimate> apply(List<StandalonePriceEstimate> items) {
        List<StandalonePriceEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
