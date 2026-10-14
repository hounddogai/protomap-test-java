package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted amortization snapshots. Empty fields match all. */
public record WeightedAmortizationSnapshotQuery(String country, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(WeightedAmortizationSnapshot item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<WeightedAmortizationSnapshot> apply(List<WeightedAmortizationSnapshot> items) {
        List<WeightedAmortizationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
