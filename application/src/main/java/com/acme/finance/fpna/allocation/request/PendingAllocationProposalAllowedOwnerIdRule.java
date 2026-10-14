package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingAllocationProposalAllowedOwnerIdRule(
        List<String> allowed) implements PendingAllocationProposalRule {
    @Override
    public List<String> check(PendingAllocationProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is out of range", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
