package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary right of use manifests. Empty fields match all. */
public record PrimaryRightOfUseManifestQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PrimaryRightOfUseManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryRightOfUseManifest> apply(List<PrimaryRightOfUseManifest> items) {
        List<PrimaryRightOfUseManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
