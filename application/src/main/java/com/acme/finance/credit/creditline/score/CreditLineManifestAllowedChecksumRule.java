package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineManifestAllowedChecksumRule(List<String> allowed) implements CreditLineManifestRule {
    @Override
    public List<String> check(CreditLineManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is out of range", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
