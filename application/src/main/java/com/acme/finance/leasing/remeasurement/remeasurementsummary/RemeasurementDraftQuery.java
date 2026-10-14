package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement drafts. Empty fields match all. */
public record RemeasurementDraftQuery(String name, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RemeasurementDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RemeasurementDraft> apply(List<RemeasurementDraft> items) {
        List<RemeasurementDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
