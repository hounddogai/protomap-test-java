package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual driver metrics. Empty fields match all. */
public record ManualDriverMetricQuery(String category, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ManualDriverMetric item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualDriverMetric> apply(List<ManualDriverMetric> items) {
        List<ManualDriverMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
