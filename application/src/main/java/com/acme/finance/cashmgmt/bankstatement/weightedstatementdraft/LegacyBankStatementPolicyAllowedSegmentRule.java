package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementPolicyAllowedSegmentRule(
        List<String> allowed) implements LegacyBankStatementPolicyRule {
    @Override
    public List<String> check(LegacyBankStatementPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is below minimum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
