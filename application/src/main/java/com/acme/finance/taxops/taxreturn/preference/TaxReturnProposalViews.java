package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnProposalViews {
    private TaxReturnProposalViews() {}

    public static TaxReturnProposalView toTaxReturnProposalView(TaxReturnProposal item) {
        return new TaxReturnProposalView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getCounterparty(), 120),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnProposalView> toTaxReturnProposalViews(List<TaxReturnProposal> items) {
        List<TaxReturnProposalView> views = new ArrayList<>();
        for (TaxReturnProposal item : items) {
            views.add(toTaxReturnProposalView(item));
        }
        return views;
    }

    public static double sumTaxReturnProposalView(TaxReturnProposalView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedSequence + (double) parsedQuantity + parsedInterestRate;
    }
}
