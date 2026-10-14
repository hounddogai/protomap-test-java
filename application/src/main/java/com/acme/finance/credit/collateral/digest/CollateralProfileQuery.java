package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects collateral profiles. Empty fields match all. */
public record CollateralProfileQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(CollateralProfile item) {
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

    public List<CollateralProfile> apply(List<CollateralProfile> items) {
        List<CollateralProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
