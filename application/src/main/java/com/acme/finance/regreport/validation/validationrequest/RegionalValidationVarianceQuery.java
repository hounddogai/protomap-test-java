package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional validation variances. Empty fields match all. */
public record RegionalValidationVarianceQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(RegionalValidationVariance item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalValidationVariance> apply(List<RegionalValidationVariance> items) {
        List<RegionalValidationVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
