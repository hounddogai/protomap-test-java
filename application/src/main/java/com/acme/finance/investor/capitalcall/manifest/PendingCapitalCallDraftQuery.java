package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending capital call drafts. Empty fields match all. */
public record PendingCapitalCallDraftQuery(String segment, double minRatio, List<String> statuses, int limit) {
    public boolean matches(PendingCapitalCallDraft item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PendingCapitalCallDraft> apply(List<PendingCapitalCallDraft> items) {
        List<PendingCapitalCallDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
