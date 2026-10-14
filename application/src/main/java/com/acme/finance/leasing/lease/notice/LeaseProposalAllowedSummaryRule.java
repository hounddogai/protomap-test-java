package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseProposalAllowedSummaryRule(List<String> allowed) implements LeaseProposalRule {
    @Override
    public List<String> check(LeaseProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
