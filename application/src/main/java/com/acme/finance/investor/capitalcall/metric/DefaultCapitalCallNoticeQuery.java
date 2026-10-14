package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default capital call notices. Empty fields match all. */
public record DefaultCapitalCallNoticeQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(DefaultCapitalCallNotice item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultCapitalCallNotice> apply(List<DefaultCapitalCallNotice> items) {
        List<DefaultCapitalCallNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
