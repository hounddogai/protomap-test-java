package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual standalone price milestones. Empty fields match all. */
public record ManualStandalonePriceMilestoneQuery(String title, int minPriority, List<String> statuses, int limit) {
    public boolean matches(ManualStandalonePriceMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<ManualStandalonePriceMilestone> apply(List<ManualStandalonePriceMilestone> items) {
        List<ManualStandalonePriceMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
