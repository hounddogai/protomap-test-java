package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global right of use requests. Empty fields match all. */
public record GlobalRightOfUseRequestQuery(String locale, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(GlobalRightOfUseRequest item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalRightOfUseRequest> apply(List<GlobalRightOfUseRequest> items) {
        List<GlobalRightOfUseRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
