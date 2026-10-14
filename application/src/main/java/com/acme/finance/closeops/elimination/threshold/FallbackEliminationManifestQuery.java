package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback elimination manifests. Empty fields match all. */
public record FallbackEliminationManifestQuery(String category, double minScore, List<String> statuses, int limit) {
    public boolean matches(FallbackEliminationManifest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<FallbackEliminationManifest> apply(List<FallbackEliminationManifest> items) {
        List<FallbackEliminationManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
