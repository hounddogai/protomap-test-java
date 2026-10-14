package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling right of use records. Empty fields match all. */
public record RollingRightOfUseRecordQuery(String title, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RollingRightOfUseRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingRightOfUseRecord> apply(List<RollingRightOfUseRecord> items) {
        List<RollingRightOfUseRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
