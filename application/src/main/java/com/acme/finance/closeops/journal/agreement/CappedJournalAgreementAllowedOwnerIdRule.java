package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedJournalAgreementAllowedOwnerIdRule(List<String> allowed) implements CappedJournalAgreementRule {
    @Override
    public List<String> check(CappedJournalAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is out of range", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
