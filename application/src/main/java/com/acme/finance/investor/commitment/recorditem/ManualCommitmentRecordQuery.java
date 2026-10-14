package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual commitment records. Empty fields match all. */
public record ManualCommitmentRecordQuery(String locale, double minMargin, List<String> statuses, int limit) {
    public boolean matches(ManualCommitmentRecord item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<ManualCommitmentRecord> apply(List<ManualCommitmentRecord> items) {
        List<ManualCommitmentRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
