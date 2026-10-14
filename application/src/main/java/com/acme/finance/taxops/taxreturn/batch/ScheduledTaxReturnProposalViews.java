package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxReturnProposalViews {
    private ScheduledTaxReturnProposalViews() {}

    public static ScheduledTaxReturnProposalView toScheduledTaxReturnProposalView(ScheduledTaxReturnProposal item) {
        return new ScheduledTaxReturnProposalView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxReturnProposalView> toScheduledTaxReturnProposalViews(List<ScheduledTaxReturnProposal> items) {
        List<ScheduledTaxReturnProposalView> views = new ArrayList<>();
        for (ScheduledTaxReturnProposal item : items) {
            views.add(toScheduledTaxReturnProposalView(item));
        }
        return views;
    }

    public static double sumScheduledTaxReturnProposalView(ScheduledTaxReturnProposalView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedMaximum + (double) parsedBatchSize + parsedAmount;
    }
}
