package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictLeaseBaselineAllowedTitleRule(List<String> allowed) implements StrictLeaseBaselineRule {
    @Override
    public List<String> check(StrictLeaseBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is missing", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
