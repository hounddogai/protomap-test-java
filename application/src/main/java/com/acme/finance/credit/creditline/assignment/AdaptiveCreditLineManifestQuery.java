package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive credit line manifests. Empty fields match all. */
public record AdaptiveCreditLineManifestQuery(String segment, double minScore, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCreditLineManifest item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveCreditLineManifest> apply(List<AdaptiveCreditLineManifest> items) {
        List<AdaptiveCreditLineManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
