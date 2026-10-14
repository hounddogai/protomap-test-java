package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default cash position assignments. Empty fields match all. */
public record DefaultCashPositionAssignmentQuery(String label, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(DefaultCashPositionAssignment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultCashPositionAssignment> apply(List<DefaultCashPositionAssignment> items) {
        List<DefaultCashPositionAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
