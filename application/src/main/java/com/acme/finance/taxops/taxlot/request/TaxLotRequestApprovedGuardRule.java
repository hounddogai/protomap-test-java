package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRequestApprovedGuardRule(int limit) implements TaxLotRequestRule {
    @Override
    public List<String> check(TaxLotRequest item) {
        if (item.isApproved() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while approved", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
