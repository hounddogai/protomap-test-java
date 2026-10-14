package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedNavProposalViews {
    private BatchedNavProposalViews() {}

    public static BatchedNavProposalView toBatchedNavProposalView(BatchedNavProposal item) {
        return new BatchedNavProposalView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSource(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedNavProposalView> toBatchedNavProposalViews(List<BatchedNavProposal> items) {
        List<BatchedNavProposalView> views = new ArrayList<>();
        for (BatchedNavProposal item : items) {
            views.add(toBatchedNavProposalView(item));
        }
        return views;
    }

    public static double sumBatchedNavProposalView(BatchedNavProposalView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedRetries + parsedScore + parsedTaxRate;
    }
}
