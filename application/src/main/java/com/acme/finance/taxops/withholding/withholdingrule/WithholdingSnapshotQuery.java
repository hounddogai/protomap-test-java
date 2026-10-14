package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding snapshots. Empty fields match all. */
public record WithholdingSnapshotQuery(String locale, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(WithholdingSnapshot item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WithholdingSnapshot> apply(List<WithholdingSnapshot> items) {
        List<WithholdingSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
