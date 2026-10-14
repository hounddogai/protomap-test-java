package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy reconciliation milestones. Empty fields match all. */
public record LegacyReconciliationMilestoneQuery(String locale, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LegacyReconciliationMilestone item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyReconciliationMilestone> apply(List<LegacyReconciliationMilestone> items) {
        List<LegacyReconciliationMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
