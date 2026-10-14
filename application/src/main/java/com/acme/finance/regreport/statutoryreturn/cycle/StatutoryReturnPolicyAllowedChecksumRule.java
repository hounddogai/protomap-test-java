package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnPolicyAllowedChecksumRule(List<String> allowed) implements StatutoryReturnPolicyRule {
    @Override
    public List<String> check(StatutoryReturnPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is inconsistent", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
