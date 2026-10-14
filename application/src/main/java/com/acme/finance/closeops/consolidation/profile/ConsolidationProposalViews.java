package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationProposalViews {
    private ConsolidationProposalViews() {}

    public static ConsolidationProposalView toConsolidationProposalView(ConsolidationProposal item) {
        return new ConsolidationProposalView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCountry(),
                Text.truncate(item.getTimezone(), 120),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationProposalView> toConsolidationProposalViews(List<ConsolidationProposal> items) {
        List<ConsolidationProposalView> views = new ArrayList<>();
        for (ConsolidationProposal item : items) {
            views.add(toConsolidationProposalView(item));
        }
        return views;
    }

    public static double sumConsolidationProposalView(ConsolidationProposalView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedApprovalLimit + (double) parsedDurationMinutes + (double) parsedAttempts;
    }
}
