package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision digests. Empty fields match all. */
public record ProvisionDigestQuery(String category, int minLimit, List<String> statuses, int limit) {
    public boolean matches(ProvisionDigest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionDigest> apply(List<ProvisionDigest> items) {
        List<ProvisionDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
