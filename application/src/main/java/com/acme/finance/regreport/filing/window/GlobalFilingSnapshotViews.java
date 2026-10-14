package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFilingSnapshotViews {
    private GlobalFilingSnapshotViews() {}

    public static GlobalFilingSnapshotView toGlobalFilingSnapshotView(GlobalFilingSnapshot item) {
        return new GlobalFilingSnapshotView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 120),
                item.getPhone(),
                Integer.toString(item.getValueDate()),
                item.getUnit(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalFilingSnapshotView> toGlobalFilingSnapshotViews(List<GlobalFilingSnapshot> items) {
        List<GlobalFilingSnapshotView> views = new ArrayList<>();
        for (GlobalFilingSnapshot item : items) {
            views.add(toGlobalFilingSnapshotView(item));
        }
        return views;
    }

    public static double sumGlobalFilingSnapshotView(GlobalFilingSnapshotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedValueDate + (double) parsedCreatedAt + parsedRatio;
    }
}
