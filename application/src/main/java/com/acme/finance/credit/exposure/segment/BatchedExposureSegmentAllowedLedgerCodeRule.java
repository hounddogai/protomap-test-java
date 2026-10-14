package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedExposureSegmentAllowedLedgerCodeRule(List<String> allowed) implements BatchedExposureSegmentRule {
    @Override
    public List<String> check(BatchedExposureSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is missing", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
