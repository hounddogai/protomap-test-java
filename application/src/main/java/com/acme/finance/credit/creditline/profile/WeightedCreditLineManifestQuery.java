package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted credit line manifests. Empty fields match all. */
public record WeightedCreditLineManifestQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WeightedCreditLineManifest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<WeightedCreditLineManifest> apply(List<WeightedCreditLineManifest> items) {
        List<WeightedCreditLineManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
