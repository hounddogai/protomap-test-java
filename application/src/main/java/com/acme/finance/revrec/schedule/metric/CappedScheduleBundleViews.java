package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedScheduleBundleViews {
    private CappedScheduleBundleViews() {}

    public static CappedScheduleBundleView toCappedScheduleBundleView(CappedScheduleBundle item) {
        return new CappedScheduleBundleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getRevision()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedScheduleBundleView> toCappedScheduleBundleViews(List<CappedScheduleBundle> items) {
        List<CappedScheduleBundleView> views = new ArrayList<>();
        for (CappedScheduleBundle item : items) {
            views.add(toCappedScheduleBundleView(item));
        }
        return views;
    }

    public static double sumCappedScheduleBundleView(CappedScheduleBundleView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
