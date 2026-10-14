package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotAgreementAllowedOwnerIdRule(List<String> allowed) implements StrictTaxLotAgreementRule {
    @Override
    public List<String> check(StrictTaxLotAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is above maximum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
