package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback provision records. Empty fields match all. */
public record FallbackProvisionRecordQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(FallbackProvisionRecord item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackProvisionRecord> apply(List<FallbackProvisionRecord> items) {
        List<FallbackProvisionRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
