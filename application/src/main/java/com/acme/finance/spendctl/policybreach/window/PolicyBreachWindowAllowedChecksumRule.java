package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachWindowAllowedChecksumRule(List<String> allowed) implements PolicyBreachWindowRule {
    @Override
    public List<String> check(PolicyBreachWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is missing", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
