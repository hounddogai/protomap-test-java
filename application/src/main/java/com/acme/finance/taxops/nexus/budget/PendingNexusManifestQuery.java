package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending nexus manifests. Empty fields match all. */
public record PendingNexusManifestQuery(String locale, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PendingNexusManifest item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingNexusManifest> apply(List<PendingNexusManifest> items) {
        List<PendingNexusManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
