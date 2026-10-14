package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict credit line scores. Empty fields match all. */
public record StrictCreditLineScoreQuery(String label, double minWeight, List<String> statuses, int limit) {
    public boolean matches(StrictCreditLineScore item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StrictCreditLineScore> apply(List<StrictCreditLineScore> items) {
        List<StrictCreditLineScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
