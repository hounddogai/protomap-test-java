package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundProposalViews {
    private FundProposalViews() {}

    public static FundProposalView toFundProposalView(FundProposal item) {
        return new FundProposalView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getPhone(),
                Text.truncate(item.getFiscalPeriod(), 80),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundProposalView> toFundProposalViews(List<FundProposal> items) {
        List<FundProposalView> views = new ArrayList<>();
        for (FundProposal item : items) {
            views.add(toFundProposalView(item));
        }
        return views;
    }

    public static double sumFundProposalView(FundProposalView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedBatchSize + parsedTaxRate + parsedMargin;
    }
}
