package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyTaxLotSegmentViews {
    private LegacyTaxLotSegmentViews() {}

    public static LegacyTaxLotSegmentView toLegacyTaxLotSegmentView(LegacyTaxLotSegment item) {
        return new LegacyTaxLotSegmentView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getOwnerId(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyTaxLotSegmentView> toLegacyTaxLotSegmentViews(List<LegacyTaxLotSegment> items) {
        List<LegacyTaxLotSegmentView> views = new ArrayList<>();
        for (LegacyTaxLotSegment item : items) {
            views.add(toLegacyTaxLotSegmentView(item));
        }
        return views;
    }

    public static double sumLegacyTaxLotSegmentView(LegacyTaxLotSegmentView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedExposure + parsedAmount;
    }
}
