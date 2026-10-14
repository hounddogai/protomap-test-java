package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global elimination scores. Empty fields match all. */
public record GlobalEliminationScoreQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(GlobalEliminationScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<GlobalEliminationScore> apply(List<GlobalEliminationScore> items) {
        List<GlobalEliminationScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
