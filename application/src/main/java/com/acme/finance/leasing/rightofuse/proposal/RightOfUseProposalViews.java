package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseProposalViews {
    private RightOfUseProposalViews() {}

    public static RightOfUseProposalView toRightOfUseProposalView(RightOfUseProposal item) {
        return new RightOfUseProposalView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getEntityCode(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getLedgerCode(), 40),
                item.getContactEmail(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseProposalView> toRightOfUseProposalViews(List<RightOfUseProposal> items) {
        List<RightOfUseProposalView> views = new ArrayList<>();
        for (RightOfUseProposal item : items) {
            views.add(toRightOfUseProposalView(item));
        }
        return views;
    }

    public static double sumRightOfUseProposalView(RightOfUseProposalView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedInterestRate + (double) parsedQuantity + (double) parsedBookingDate;
    }
}
