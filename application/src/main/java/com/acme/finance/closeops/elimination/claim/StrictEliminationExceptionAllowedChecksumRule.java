package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictEliminationExceptionAllowedChecksumRule(
        List<String> allowed) implements StrictEliminationExceptionRule {
    @Override
    public List<String> check(StrictEliminationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is stale", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
