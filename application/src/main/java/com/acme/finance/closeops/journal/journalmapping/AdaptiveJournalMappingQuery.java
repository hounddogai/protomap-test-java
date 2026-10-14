package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive journal mappings. Empty fields match all. */
public record AdaptiveJournalMappingQuery(String title, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(AdaptiveJournalMapping item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveJournalMapping> apply(List<AdaptiveJournalMapping> items) {
        List<AdaptiveJournalMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
