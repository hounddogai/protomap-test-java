package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultStandalonePriceProposalViews {
    private DefaultStandalonePriceProposalViews() {}

    public static DefaultStandalonePriceProposalView toDefaultStandalonePriceProposalView(DefaultStandalonePriceProposal item) {
        return new DefaultStandalonePriceProposalView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getRegion(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultStandalonePriceProposalView> toDefaultStandalonePriceProposalViews(List<DefaultStandalonePriceProposal> items) {
        List<DefaultStandalonePriceProposalView> views = new ArrayList<>();
        for (DefaultStandalonePriceProposal item : items) {
            views.add(toDefaultStandalonePriceProposalView(item));
        }
        return views;
    }

    public static double sumDefaultStandalonePriceProposalView(DefaultStandalonePriceProposalView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedRatio + (double) parsedBookingDate + (double) parsedSequence;
    }
}
