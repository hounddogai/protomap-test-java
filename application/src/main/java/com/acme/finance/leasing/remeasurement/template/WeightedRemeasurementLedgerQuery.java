package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted remeasurement ledgers. Empty fields match all. */
public record WeightedRemeasurementLedgerQuery(String name, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(WeightedRemeasurementLedger item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedRemeasurementLedger> apply(List<WeightedRemeasurementLedger> items) {
        List<WeightedRemeasurementLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
