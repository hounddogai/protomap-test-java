package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedFilingBatchViews {
    private CappedFilingBatchViews() {}

    public static CappedFilingBatchView toCappedFilingBatchView(CappedFilingBatch item) {
        return new CappedFilingBatchView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedFilingBatchView> toCappedFilingBatchViews(List<CappedFilingBatch> items) {
        List<CappedFilingBatchView> views = new ArrayList<>();
        for (CappedFilingBatch item : items) {
            views.add(toCappedFilingBatchView(item));
        }
        return views;
    }

    public static double sumCappedFilingBatchView(CappedFilingBatchView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedFxRate + (double) parsedBookingDate + (double) parsedSequence;
    }
}
