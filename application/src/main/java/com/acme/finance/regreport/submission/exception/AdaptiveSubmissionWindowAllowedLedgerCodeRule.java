package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionWindowAllowedLedgerCodeRule(
        List<String> allowed) implements AdaptiveSubmissionWindowRule {
    @Override
    public List<String> check(AdaptiveSubmissionWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is unknown", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
