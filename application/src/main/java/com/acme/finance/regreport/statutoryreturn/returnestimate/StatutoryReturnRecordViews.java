package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnRecordViews {
    private StatutoryReturnRecordViews() {}

    public static StatutoryReturnRecordView toStatutoryReturnRecordView(StatutoryReturnRecord item) {
        return new StatutoryReturnRecordView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                item.getSource(),
                item.getSegment(),
                item.getChannel(),
                String.valueOf(item.isPinned()),
                item.getSummary(),
                Integer.toString(item.getValueDate()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnRecordView> toStatutoryReturnRecordViews(List<StatutoryReturnRecord> items) {
        List<StatutoryReturnRecordView> views = new ArrayList<>();
        for (StatutoryReturnRecord item : items) {
            views.add(toStatutoryReturnRecordView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnRecordView(StatutoryReturnRecordView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedValueDate;
    }
}
