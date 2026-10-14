package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling collateral batches. Empty fields match all. */
public record RollingCollateralBatchQuery(String locale, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(RollingCollateralBatch item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingCollateralBatch> apply(List<RollingCollateralBatch> items) {
        List<RollingCollateralBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
