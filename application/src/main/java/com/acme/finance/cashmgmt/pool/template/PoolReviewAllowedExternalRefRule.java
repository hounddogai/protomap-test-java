package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PoolReviewAllowedExternalRefRule(List<String> allowed) implements PoolReviewRule {
    @Override
    public List<String> check(PoolReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is duplicated", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
