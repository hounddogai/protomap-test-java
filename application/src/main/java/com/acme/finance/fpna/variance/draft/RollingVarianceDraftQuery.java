package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling variance drafts. Empty fields match all. */
public record RollingVarianceDraftQuery(String unit, int minRevision, List<String> statuses, int limit) {
    public boolean matches(RollingVarianceDraft item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<RollingVarianceDraft> apply(List<RollingVarianceDraft> items) {
        List<RollingVarianceDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
