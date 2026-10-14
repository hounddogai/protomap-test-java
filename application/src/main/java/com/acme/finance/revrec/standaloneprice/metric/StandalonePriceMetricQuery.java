package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price metrics. Empty fields match all. */
public record StandalonePriceMetricQuery(String locale, double minWeight, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceMetric item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceMetric> apply(List<StandalonePriceMetric> items) {
        List<StandalonePriceMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
