package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling provision summaries. Empty fields match all. */
public record RollingProvisionSummaryQuery(String segment, int minRevision, List<String> statuses, int limit) {
    public boolean matches(RollingProvisionSummary item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingProvisionSummary> apply(List<RollingProvisionSummary> items) {
        List<RollingProvisionSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
