package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual credit line scores. Empty fields match all. */
public record ManualCreditLineScoreQuery(String label, double minAmount, List<String> statuses, int limit) {
    public boolean matches(ManualCreditLineScore item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualCreditLineScore> apply(List<ManualCreditLineScore> items) {
        List<ManualCreditLineScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
