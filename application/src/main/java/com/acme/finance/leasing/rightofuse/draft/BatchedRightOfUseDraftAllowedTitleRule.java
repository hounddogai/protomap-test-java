package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedRightOfUseDraftAllowedTitleRule(List<String> allowed) implements BatchedRightOfUseDraftRule {
    @Override
    public List<String> check(BatchedRightOfUseDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
