package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding estimates. Empty fields match all. */
public record WithholdingEstimateQuery(String name, double minAmount, List<String> statuses, int limit) {
    public boolean matches(WithholdingEstimate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<WithholdingEstimate> apply(List<WithholdingEstimate> items) {
        List<WithholdingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
