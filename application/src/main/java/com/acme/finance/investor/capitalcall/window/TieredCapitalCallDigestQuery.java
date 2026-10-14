package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered capital call digests. Empty fields match all. */
public record TieredCapitalCallDigestQuery(String channel, double minMargin, List<String> statuses, int limit) {
    public boolean matches(TieredCapitalCallDigest item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<TieredCapitalCallDigest> apply(List<TieredCapitalCallDigest> items) {
        List<TieredCapitalCallDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
