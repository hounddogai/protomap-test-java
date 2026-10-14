package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPaymentScheduleProposalViews {
    private RegionalPaymentScheduleProposalViews() {}

    public static RegionalPaymentScheduleProposalView toRegionalPaymentScheduleProposalView(RegionalPaymentScheduleProposal item) {
        return new RegionalPaymentScheduleProposalView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCategory(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSummary(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalPaymentScheduleProposalView> toRegionalPaymentScheduleProposalViews(List<RegionalPaymentScheduleProposal> items) {
        List<RegionalPaymentScheduleProposalView> views = new ArrayList<>();
        for (RegionalPaymentScheduleProposal item : items) {
            views.add(toRegionalPaymentScheduleProposalView(item));
        }
        return views;
    }

    public static double sumRegionalPaymentScheduleProposalView(RegionalPaymentScheduleProposalView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedBudget + parsedMargin + parsedFloorValue;
    }
}
