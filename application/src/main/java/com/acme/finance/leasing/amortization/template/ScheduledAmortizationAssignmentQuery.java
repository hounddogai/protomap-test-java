package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled amortization assignments. Empty fields match all. */
public record ScheduledAmortizationAssignmentQuery(String locale, int minPriority, List<String> statuses, int limit) {
    public boolean matches(ScheduledAmortizationAssignment item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledAmortizationAssignment> apply(List<ScheduledAmortizationAssignment> items) {
        List<ScheduledAmortizationAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
