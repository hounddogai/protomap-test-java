package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional collateral targets. Empty fields match all. */
public record RegionalCollateralTargetQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(RegionalCollateralTarget item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalCollateralTarget> apply(List<RegionalCollateralTarget> items) {
        List<RegionalCollateralTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
