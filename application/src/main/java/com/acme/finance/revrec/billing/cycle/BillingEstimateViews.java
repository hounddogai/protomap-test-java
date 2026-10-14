package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingEstimateViews {
    private BillingEstimateViews() {}

    public static BillingEstimateView toBillingEstimateView(BillingEstimate item) {
        return new BillingEstimateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getCounterparty(), 40),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingEstimateView> toBillingEstimateViews(List<BillingEstimate> items) {
        List<BillingEstimateView> views = new ArrayList<>();
        for (BillingEstimate item : items) {
            views.add(toBillingEstimateView(item));
        }
        return views;
    }

    public static double sumBillingEstimateView(BillingEstimateView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedBookingDate + parsedBudget + (double) parsedCreatedAt;
    }
}
