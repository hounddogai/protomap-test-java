package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralRequestAllowedChecksumRule(List<String> allowed) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is too long", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
