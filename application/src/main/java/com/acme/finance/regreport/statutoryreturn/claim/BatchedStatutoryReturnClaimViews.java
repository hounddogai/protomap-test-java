package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedStatutoryReturnClaimViews {
    private BatchedStatutoryReturnClaimViews() {}

    public static BatchedStatutoryReturnClaimView toBatchedStatutoryReturnClaimView(BatchedStatutoryReturnClaim item) {
        return new BatchedStatutoryReturnClaimView(
                item.getCode(),
                item.getLabel(),
                item.getCurrency(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getCostCenter(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedStatutoryReturnClaimView> toBatchedStatutoryReturnClaimViews(List<BatchedStatutoryReturnClaim> items) {
        List<BatchedStatutoryReturnClaimView> views = new ArrayList<>();
        for (BatchedStatutoryReturnClaim item : items) {
            views.add(toBatchedStatutoryReturnClaimView(item));
        }
        return views;
    }

    public static double sumBatchedStatutoryReturnClaimView(BatchedStatutoryReturnClaimView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedLimit + parsedFxRate + (double) parsedBookingDate;
    }
}
