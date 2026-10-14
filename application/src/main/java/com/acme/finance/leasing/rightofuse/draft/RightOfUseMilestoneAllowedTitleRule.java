package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseMilestoneAllowedTitleRule(List<String> allowed) implements RightOfUseMilestoneRule {
    @Override
    public List<String> check(RightOfUseMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is inconsistent", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
