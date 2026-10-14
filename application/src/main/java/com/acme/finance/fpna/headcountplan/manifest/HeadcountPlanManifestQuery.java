package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan manifests. Empty fields match all. */
public record HeadcountPlanManifestQuery(String unit, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanManifest item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanManifest> apply(List<HeadcountPlanManifest> items) {
        List<HeadcountPlanManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
