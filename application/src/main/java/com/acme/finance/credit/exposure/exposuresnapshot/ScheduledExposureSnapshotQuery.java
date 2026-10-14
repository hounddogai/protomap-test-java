package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled exposure snapshots. Empty fields match all. */
public record ScheduledExposureSnapshotQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(ScheduledExposureSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledExposureSnapshot> apply(List<ScheduledExposureSnapshot> items) {
        List<ScheduledExposureSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
