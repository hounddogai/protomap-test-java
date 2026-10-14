package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return records. Empty fields match all. */
public record StatutoryReturnRecordQuery(String source, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnRecord item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnRecord> apply(List<StatutoryReturnRecord> items) {
        List<StatutoryReturnRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
