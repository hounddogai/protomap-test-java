package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling filing baselines. Empty fields match all. */
public record RollingFilingBaselineQuery(String label, int minRevision, List<String> statuses, int limit) {
    public boolean matches(RollingFilingBaseline item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<RollingFilingBaseline> apply(List<RollingFilingBaseline> items) {
        List<RollingFilingBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
