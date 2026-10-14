package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineProfileViews {
    private CreditLineProfileViews() {}

    public static CreditLineProfileView toCreditLineProfileView(CreditLineProfile item) {
        return new CreditLineProfileView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineProfileView> toCreditLineProfileViews(List<CreditLineProfile> items) {
        List<CreditLineProfileView> views = new ArrayList<>();
        for (CreditLineProfile item : items) {
            views.add(toCreditLineProfileView(item));
        }
        return views;
    }

    public static double sumCreditLineProfileView(CreditLineProfileView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedBatchSize + (double) parsedBookingDate + (double) parsedRetries;
    }
}
