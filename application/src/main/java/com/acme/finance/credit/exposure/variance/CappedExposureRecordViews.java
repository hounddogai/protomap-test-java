package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedExposureRecordViews {
    private CappedExposureRecordViews() {}

    public static CappedExposureRecordView toCappedExposureRecordView(CappedExposureRecord item) {
        return new CappedExposureRecordView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getPhone(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedExposureRecordView> toCappedExposureRecordViews(List<CappedExposureRecord> items) {
        List<CappedExposureRecordView> views = new ArrayList<>();
        for (CappedExposureRecord item : items) {
            views.add(toCappedExposureRecordView(item));
        }
        return views;
    }

    public static double sumCappedExposureRecordView(CappedExposureRecordView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedMargin + parsedTaxRate;
    }
}
