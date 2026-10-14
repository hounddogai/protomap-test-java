package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual journal adjustments. Empty fields match all. */
public record ManualJournalAdjustmentQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ManualJournalAdjustment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualJournalAdjustment> apply(List<ManualJournalAdjustment> items) {
        List<ManualJournalAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
