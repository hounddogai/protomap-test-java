package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary filing exceptions. Empty fields match all. */
public record PrimaryFilingExceptionQuery(String channel, double minRate, List<String> statuses, int limit) {
    public boolean matches(PrimaryFilingException item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryFilingException> apply(List<PrimaryFilingException> items) {
        List<PrimaryFilingException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
