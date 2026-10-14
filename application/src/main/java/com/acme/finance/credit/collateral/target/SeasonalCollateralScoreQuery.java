package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal collateral scores. Empty fields match all. */
public record SeasonalCollateralScoreQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(SeasonalCollateralScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<SeasonalCollateralScore> apply(List<SeasonalCollateralScore> items) {
        List<SeasonalCollateralScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
