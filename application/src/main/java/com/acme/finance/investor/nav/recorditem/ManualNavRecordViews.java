package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualNavRecordViews {
    private ManualNavRecordViews() {}

    public static ManualNavRecordView toManualNavRecordView(ManualNavRecord item) {
        return new ManualNavRecordView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCountry(), 64),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getCounterparty(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualNavRecordView> toManualNavRecordViews(List<ManualNavRecord> items) {
        List<ManualNavRecordView> views = new ArrayList<>();
        for (ManualNavRecord item : items) {
            views.add(toManualNavRecordView(item));
        }
        return views;
    }

    public static double sumManualNavRecordView(ManualNavRecordView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedSequence;
    }
}
