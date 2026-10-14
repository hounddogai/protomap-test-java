package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global credit line targets. Empty fields match all. */
public record GlobalCreditLineTargetQuery(String category, double minWeight, List<String> statuses, int limit) {
    public boolean matches(GlobalCreditLineTarget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<GlobalCreditLineTarget> apply(List<GlobalCreditLineTarget> items) {
        List<GlobalCreditLineTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
