package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PoolClaimAllowedCategoryRule(List<String> allowed) implements PoolClaimRule {
    @Override
    public List<String> check(PoolClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
