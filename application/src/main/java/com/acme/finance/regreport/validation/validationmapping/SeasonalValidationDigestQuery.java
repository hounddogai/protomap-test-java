package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal validation digests. Empty fields match all. */
public record SeasonalValidationDigestQuery(String region, double minMargin, List<String> statuses, int limit) {
    public boolean matches(SeasonalValidationDigest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalValidationDigest> apply(List<SeasonalValidationDigest> items) {
        List<SeasonalValidationDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
