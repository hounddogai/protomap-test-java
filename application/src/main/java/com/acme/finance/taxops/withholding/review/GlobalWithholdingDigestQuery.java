package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global withholding digests. Empty fields match all. */
public record GlobalWithholdingDigestQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(GlobalWithholdingDigest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalWithholdingDigest> apply(List<GlobalWithholdingDigest> items) {
        List<GlobalWithholdingDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
