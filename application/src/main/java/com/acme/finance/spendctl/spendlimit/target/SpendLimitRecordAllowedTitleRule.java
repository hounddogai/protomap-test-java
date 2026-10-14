package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitRecordAllowedTitleRule(List<String> allowed) implements SpendLimitRecordRule {
    @Override
    public List<String> check(SpendLimitRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
