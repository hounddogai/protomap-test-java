package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanCheckpointAllowedTitleRule(
        List<String> allowed) implements PendingHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PendingHeadcountPlanCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is above maximum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
