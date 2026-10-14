package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptivePolicyBreachWindowAllowedTitleRule(
        List<String> allowed) implements AdaptivePolicyBreachWindowRule {
    @Override
    public List<String> check(AdaptivePolicyBreachWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
