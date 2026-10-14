package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped exposure records. Empty fields match all. */
public record CappedExposureRecordQuery(String name, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(CappedExposureRecord item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedExposureRecord> apply(List<CappedExposureRecord> items) {
        List<CappedExposureRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
