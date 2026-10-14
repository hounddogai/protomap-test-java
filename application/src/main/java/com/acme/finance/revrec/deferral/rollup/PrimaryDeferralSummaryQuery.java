package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary deferral summaries. Empty fields match all. */
public record PrimaryDeferralSummaryQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PrimaryDeferralSummary item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryDeferralSummary> apply(List<PrimaryDeferralSummary> items) {
        List<PrimaryDeferralSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
