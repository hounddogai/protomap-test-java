package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingDraftAllowedChannelRule(List<String> allowed) implements RatingDraftRule {
    @Override
    public List<String> check(RatingDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is duplicated", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
