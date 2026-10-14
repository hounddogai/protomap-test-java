package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient provision bundles. Empty fields match all. */
public record LenientProvisionBundleQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(LenientProvisionBundle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<LenientProvisionBundle> apply(List<LenientProvisionBundle> items) {
        List<LenientProvisionBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
