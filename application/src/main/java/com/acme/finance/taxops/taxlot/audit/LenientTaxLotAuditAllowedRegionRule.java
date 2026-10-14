package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientTaxLotAuditAllowedRegionRule(List<String> allowed) implements LenientTaxLotAuditRule {
    @Override
    public List<String> check(LenientTaxLotAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is not allowed", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
