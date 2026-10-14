package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects variance rollups. Empty fields match all. */
public record VarianceRollupQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(VarianceRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<VarianceRollup> apply(List<VarianceRollup> items) {
        List<VarianceRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
