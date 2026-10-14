package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending tax lot checkpoints. Empty fields match all. */
public record PendingTaxLotCheckpointQuery(String source, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PendingTaxLotCheckpoint item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<PendingTaxLotCheckpoint> apply(List<PendingTaxLotCheckpoint> items) {
        List<PendingTaxLotCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
