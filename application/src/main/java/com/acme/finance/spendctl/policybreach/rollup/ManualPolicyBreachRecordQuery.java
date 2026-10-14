package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual policy breach records. Empty fields match all. */
public record ManualPolicyBreachRecordQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(ManualPolicyBreachRecord item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualPolicyBreachRecord> apply(List<ManualPolicyBreachRecord> items) {
        List<ManualPolicyBreachRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
