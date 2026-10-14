package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveBankStatementRecordViews {
    private AdaptiveBankStatementRecordViews() {}

    public static AdaptiveBankStatementRecordView toAdaptiveBankStatementRecordView(AdaptiveBankStatementRecord item) {
        return new AdaptiveBankStatementRecordView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getEntityCode(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveBankStatementRecordView> toAdaptiveBankStatementRecordViews(List<AdaptiveBankStatementRecord> items) {
        List<AdaptiveBankStatementRecordView> views = new ArrayList<>();
        for (AdaptiveBankStatementRecord item : items) {
            views.add(toAdaptiveBankStatementRecordView(item));
        }
        return views;
    }

    public static double sumAdaptiveBankStatementRecordView(AdaptiveBankStatementRecordView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedMinimum + parsedDiscount;
    }
}
