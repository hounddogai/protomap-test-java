package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending driver manifests. Empty fields match all. */
public record PendingDriverManifestQuery(String source, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(PendingDriverManifest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingDriverManifest> apply(List<PendingDriverManifest> items) {
        List<PendingDriverManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
