package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralRecordViews {
    private DeferralRecordViews() {}

    public static DeferralRecordView toDeferralRecordView(DeferralRecord item) {
        return new DeferralRecordView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCounterparty(),
                Text.truncate(item.getChannel(), 80),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralRecordView> toDeferralRecordViews(List<DeferralRecord> items) {
        List<DeferralRecordView> views = new ArrayList<>();
        for (DeferralRecord item : items) {
            views.add(toDeferralRecordView(item));
        }
        return views;
    }

    public static double sumDeferralRecordView(DeferralRecordView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedRate + parsedWeight;
    }
}
