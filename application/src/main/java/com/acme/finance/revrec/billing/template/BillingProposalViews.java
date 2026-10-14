package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingProposalViews {
    private BillingProposalViews() {}

    public static BillingProposalView toBillingProposalView(BillingProposal item) {
        return new BillingProposalView(
                item.getCode(),
                item.getTitle(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingProposalView> toBillingProposalViews(List<BillingProposal> items) {
        List<BillingProposalView> views = new ArrayList<>();
        for (BillingProposal item : items) {
            views.add(toBillingProposalView(item));
        }
        return views;
    }

    public static double sumBillingProposalView(BillingProposalView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedDiscount + parsedAmount;
    }
}
