package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachOverrideAllowedChannelRule(
        List<String> allowed) implements PrimaryPolicyBreachOverrideRule {
    @Override
    public List<String> check(PrimaryPolicyBreachOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is unknown", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
