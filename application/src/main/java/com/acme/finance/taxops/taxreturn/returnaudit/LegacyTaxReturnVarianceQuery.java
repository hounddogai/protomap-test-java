package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy tax return variances. Empty fields match all. */
public record LegacyTaxReturnVarianceQuery(String source, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(LegacyTaxReturnVariance item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyTaxReturnVariance> apply(List<LegacyTaxReturnVariance> items) {
        List<LegacyTaxReturnVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
