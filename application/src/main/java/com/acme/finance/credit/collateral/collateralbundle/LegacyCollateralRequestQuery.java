package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy collateral requests. Empty fields match all. */
public record LegacyCollateralRequestQuery(String source, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LegacyCollateralRequest item) {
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

    public List<LegacyCollateralRequest> apply(List<LegacyCollateralRequest> items) {
        List<LegacyCollateralRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
