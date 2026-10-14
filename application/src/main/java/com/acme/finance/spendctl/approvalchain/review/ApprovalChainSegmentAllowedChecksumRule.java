package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSegmentAllowedChecksumRule(List<String> allowed) implements ApprovalChainSegmentRule {
    @Override
    public List<String> check(ApprovalChainSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is unknown", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
