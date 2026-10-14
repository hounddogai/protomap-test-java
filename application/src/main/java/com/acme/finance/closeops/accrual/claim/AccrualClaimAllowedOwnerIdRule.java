package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualClaimAllowedOwnerIdRule(List<String> allowed) implements AccrualClaimRule {
    @Override
    public List<String> check(AccrualClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is duplicated", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
