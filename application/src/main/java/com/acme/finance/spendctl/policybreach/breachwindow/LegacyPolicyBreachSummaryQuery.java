package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy policy breach summaries. Empty fields match all. */
public record LegacyPolicyBreachSummaryQuery(String label, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LegacyPolicyBreachSummary item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LegacyPolicyBreachSummary> apply(List<LegacyPolicyBreachSummary> items) {
        List<LegacyPolicyBreachSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
