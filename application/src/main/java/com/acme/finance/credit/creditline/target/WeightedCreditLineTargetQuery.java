package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted credit line targets. Empty fields match all. */
public record WeightedCreditLineTargetQuery(String country, double minWeight, List<String> statuses, int limit) {
    public boolean matches(WeightedCreditLineTarget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<WeightedCreditLineTarget> apply(List<WeightedCreditLineTarget> items) {
        List<WeightedCreditLineTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
