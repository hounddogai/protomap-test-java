package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavMappingAllowedChecksumRule(List<String> allowed) implements NavMappingRule {
    @Override
    public List<String> check(NavMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is unknown", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
