package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitDigestAllowedReviewerRule(List<String> allowed) implements PrimarySpendLimitDigestRule {
    @Override
    public List<String> check(PrimarySpendLimitDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is blocked", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
