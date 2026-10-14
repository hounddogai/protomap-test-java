package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient standalone price manifests. Empty fields match all. */
public record LenientStandalonePriceManifestQuery(String region, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(LenientStandalonePriceManifest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientStandalonePriceManifest> apply(List<LenientStandalonePriceManifest> items) {
        List<LenientStandalonePriceManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
