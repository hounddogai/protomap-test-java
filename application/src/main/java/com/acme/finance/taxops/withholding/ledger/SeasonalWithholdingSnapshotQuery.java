package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal withholding snapshots. Empty fields match all. */
public record SeasonalWithholdingSnapshotQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(SeasonalWithholdingSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalWithholdingSnapshot> apply(List<SeasonalWithholdingSnapshot> items) {
        List<SeasonalWithholdingSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
