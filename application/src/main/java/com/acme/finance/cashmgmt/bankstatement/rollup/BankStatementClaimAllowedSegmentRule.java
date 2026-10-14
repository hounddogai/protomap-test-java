package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementClaimAllowedSegmentRule(List<String> allowed) implements BankStatementClaimRule {
    @Override
    public List<String> check(BankStatementClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is above maximum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
