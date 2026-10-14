package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched collateral baselines. Empty fields match all. */
public record BatchedCollateralBaselineQuery(String channel, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(BatchedCollateralBaseline item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedCollateralBaseline> apply(List<BatchedCollateralBaseline> items) {
        List<BatchedCollateralBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
