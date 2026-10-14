package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingTemplateAllowedTitleRule(List<String> allowed) implements RatingTemplateRule {
    @Override
    public List<String> check(RatingTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
