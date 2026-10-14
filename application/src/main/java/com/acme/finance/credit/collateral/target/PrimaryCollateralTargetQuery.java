package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary collateral targets. Empty fields match all. */
public record PrimaryCollateralTargetQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PrimaryCollateralTarget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryCollateralTarget> apply(List<PrimaryCollateralTarget> items) {
        List<PrimaryCollateralTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
