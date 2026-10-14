package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTaxLotSegmentViews {
    private PendingTaxLotSegmentViews() {}

    public static PendingTaxLotSegmentView toPendingTaxLotSegmentView(PendingTaxLotSegment item) {
        return new PendingTaxLotSegmentView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChecksum(), 40),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTaxLotSegmentView> toPendingTaxLotSegmentViews(List<PendingTaxLotSegment> items) {
        List<PendingTaxLotSegmentView> views = new ArrayList<>();
        for (PendingTaxLotSegment item : items) {
            views.add(toPendingTaxLotSegmentView(item));
        }
        return views;
    }

    public static double sumPendingTaxLotSegmentView(PendingTaxLotSegmentView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedTaxRate + parsedExposure + parsedPrincipal;
    }
}
