package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted scenario plans. Empty fields match all. */
public record WeightedScenarioPlanQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WeightedScenarioPlan item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<WeightedScenarioPlan> apply(List<WeightedScenarioPlan> items) {
        List<WeightedScenarioPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
