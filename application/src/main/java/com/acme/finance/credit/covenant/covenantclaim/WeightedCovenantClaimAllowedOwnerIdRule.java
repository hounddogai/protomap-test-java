package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantClaimAllowedOwnerIdRule(List<String> allowed) implements WeightedCovenantClaimRule {
    @Override
    public List<String> check(WeightedCovenantClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is stale", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
