package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingQuotaAllowedTitleRule(List<String> allowed) implements RatingQuotaRule {
    @Override
    public List<String> check(RatingQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
