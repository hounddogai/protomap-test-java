package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax lot entries. Empty fields match all. */
public record TaxLotEntryQuery(String name, int minVersion, List<String> statuses, int limit) {
    public boolean matches(TaxLotEntry item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<TaxLotEntry> apply(List<TaxLotEntry> items) {
        List<TaxLotEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
