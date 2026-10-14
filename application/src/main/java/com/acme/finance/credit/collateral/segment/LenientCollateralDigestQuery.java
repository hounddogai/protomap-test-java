package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient collateral digests. Empty fields match all. */
public record LenientCollateralDigestQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(LenientCollateralDigest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCollateralDigest> apply(List<LenientCollateralDigest> items) {
        List<LenientCollateralDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
