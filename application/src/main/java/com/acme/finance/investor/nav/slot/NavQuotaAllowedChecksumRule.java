package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavQuotaAllowedChecksumRule(List<String> allowed) implements NavQuotaRule {
    @Override
    public List<String> check(NavQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is not allowed", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
