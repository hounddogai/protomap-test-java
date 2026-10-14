package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual accrual windows. Empty fields match all. */
public record ManualAccrualWindowQuery(String label, double minRatio, List<String> statuses, int limit) {
    public boolean matches(ManualAccrualWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualAccrualWindow> apply(List<ManualAccrualWindow> items) {
        List<ManualAccrualWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
