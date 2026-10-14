package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling remeasurement summaries. Empty fields match all. */
public record RollingRemeasurementSummaryQuery(String source, int minVersion, List<String> statuses, int limit) {
    public boolean matches(RollingRemeasurementSummary item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingRemeasurementSummary> apply(List<RollingRemeasurementSummary> items) {
        List<RollingRemeasurementSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
