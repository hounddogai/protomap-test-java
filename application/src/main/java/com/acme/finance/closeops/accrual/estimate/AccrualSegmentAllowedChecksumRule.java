package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualSegmentAllowedChecksumRule(List<String> allowed) implements AccrualSegmentRule {
    @Override
    public List<String> check(AccrualSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is out of range", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
