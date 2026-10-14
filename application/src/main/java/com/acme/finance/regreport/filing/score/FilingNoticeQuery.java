package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects filing notices. Empty fields match all. */
public record FilingNoticeQuery(String region, int minRetries, List<String> statuses, int limit) {
    public boolean matches(FilingNotice item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FilingNotice> apply(List<FilingNotice> items) {
        List<FilingNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
