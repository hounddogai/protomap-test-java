package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted scenario cycles. Empty fields match all. */
public record WeightedScenarioCycleQuery(String source, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(WeightedScenarioCycle item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedScenarioCycle> apply(List<WeightedScenarioCycle> items) {
        List<WeightedScenarioCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
