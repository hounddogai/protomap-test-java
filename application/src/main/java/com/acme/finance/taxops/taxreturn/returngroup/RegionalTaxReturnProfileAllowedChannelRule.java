package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfileAllowedChannelRule(List<String> allowed) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is blocked", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
