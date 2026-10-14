package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global validation digests. Empty fields match all. */
public record GlobalValidationDigestQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(GlobalValidationDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<GlobalValidationDigest> apply(List<GlobalValidationDigest> items) {
        List<GlobalValidationDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
