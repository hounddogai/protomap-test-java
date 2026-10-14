package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional journal ledgers. Empty fields match all. */
public record RegionalJournalLedgerQuery(String region, int minLimit, List<String> statuses, int limit) {
    public boolean matches(RegionalJournalLedger item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalJournalLedger> apply(List<RegionalJournalLedger> items) {
        List<RegionalJournalLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
