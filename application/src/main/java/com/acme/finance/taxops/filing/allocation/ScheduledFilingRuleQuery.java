package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled filing rules. Empty fields match all. */
public record ScheduledFilingRuleQuery(String category, int minSequence, List<String> statuses, int limit) {
    public boolean matches(ScheduledFilingRule item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledFilingRule> apply(List<ScheduledFilingRule> items) {
        List<ScheduledFilingRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
