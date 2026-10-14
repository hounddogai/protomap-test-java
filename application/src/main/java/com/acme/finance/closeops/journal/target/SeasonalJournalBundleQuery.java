package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal journal bundles. Empty fields match all. */
public record SeasonalJournalBundleQuery(String source, int minSequence, List<String> statuses, int limit) {
    public boolean matches(SeasonalJournalBundle item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<SeasonalJournalBundle> apply(List<SeasonalJournalBundle> items) {
        List<SeasonalJournalBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
