package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionReviewAllowedSummaryRule(List<String> allowed) implements ProvisionReviewRule {
    @Override
    public List<String> check(ProvisionReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is missing", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
