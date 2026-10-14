package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedExposureSegmentViews {
    private BatchedExposureSegmentViews() {}

    public static BatchedExposureSegmentView toBatchedExposureSegmentView(BatchedExposureSegment item) {
        return new BatchedExposureSegmentView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getLedgerCode(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedExposureSegmentView> toBatchedExposureSegmentViews(List<BatchedExposureSegment> items) {
        List<BatchedExposureSegmentView> views = new ArrayList<>();
        for (BatchedExposureSegment item : items) {
            views.add(toBatchedExposureSegmentView(item));
        }
        return views;
    }

    public static double sumBatchedExposureSegmentView(BatchedExposureSegmentView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedAmount + parsedFxRate + parsedRatio;
    }
}
