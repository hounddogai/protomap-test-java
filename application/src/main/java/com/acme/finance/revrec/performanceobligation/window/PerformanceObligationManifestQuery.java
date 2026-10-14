package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation manifests. Empty fields match all. */
public record PerformanceObligationManifestQuery(
        String source,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(PerformanceObligationManifest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationManifest> apply(List<PerformanceObligationManifest> items) {
        List<PerformanceObligationManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
