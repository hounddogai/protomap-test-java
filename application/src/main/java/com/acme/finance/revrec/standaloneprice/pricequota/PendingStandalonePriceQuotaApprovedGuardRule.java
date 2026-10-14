package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceQuotaApprovedGuardRule(double limit) implements PendingStandalonePriceQuotaRule {
    @Override
    public List<String> check(PendingStandalonePriceQuota item) {
        if (item.isApproved() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while approved", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
