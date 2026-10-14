package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary receipt manifests. Empty fields match all. */
public record PrimaryReceiptManifestQuery(String country, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(PrimaryReceiptManifest item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryReceiptManifest> apply(List<PrimaryReceiptManifest> items) {
        List<PrimaryReceiptManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
