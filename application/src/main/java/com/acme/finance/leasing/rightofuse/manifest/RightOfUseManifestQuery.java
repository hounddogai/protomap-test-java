package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects right of use manifests. Empty fields match all. */
public record RightOfUseManifestQuery(String locale, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(RightOfUseManifest item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RightOfUseManifest> apply(List<RightOfUseManifest> items) {
        List<RightOfUseManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
