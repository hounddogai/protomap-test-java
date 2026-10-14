package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending remeasurement proposals. Empty fields match all. */
public record PendingRemeasurementProposalQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PendingRemeasurementProposal item) {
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

    public List<PendingRemeasurementProposal> apply(List<PendingRemeasurementProposal> items) {
        List<PendingRemeasurementProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
