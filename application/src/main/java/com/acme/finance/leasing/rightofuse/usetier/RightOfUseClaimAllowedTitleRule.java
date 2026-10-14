package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseClaimAllowedTitleRule(List<String> allowed) implements RightOfUseClaimRule {
    @Override
    public List<String> check(RightOfUseClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
