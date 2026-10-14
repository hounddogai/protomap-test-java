package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback withholding digests. Empty fields match all. */
public record FallbackWithholdingDigestQuery(String source, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(FallbackWithholdingDigest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackWithholdingDigest> apply(List<FallbackWithholdingDigest> items) {
        List<FallbackWithholdingDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
