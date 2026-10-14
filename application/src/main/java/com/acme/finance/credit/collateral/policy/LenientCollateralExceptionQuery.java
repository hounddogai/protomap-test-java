package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient collateral exceptions. Empty fields match all. */
public record LenientCollateralExceptionQuery(String source, int minLimit, List<String> statuses, int limit) {
    public boolean matches(LenientCollateralException item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCollateralException> apply(List<LenientCollateralException> items) {
        List<LenientCollateralException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
