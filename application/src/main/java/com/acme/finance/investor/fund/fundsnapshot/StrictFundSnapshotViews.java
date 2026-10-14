package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictFundSnapshotViews {
    private StrictFundSnapshotViews() {}

    public static StrictFundSnapshotView toStrictFundSnapshotView(StrictFundSnapshot item) {
        return new StrictFundSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getInvoiceRef(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictFundSnapshotView> toStrictFundSnapshotViews(List<StrictFundSnapshot> items) {
        List<StrictFundSnapshotView> views = new ArrayList<>();
        for (StrictFundSnapshot item : items) {
            views.add(toStrictFundSnapshotView(item));
        }
        return views;
    }

    public static double sumStrictFundSnapshotView(StrictFundSnapshotView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedPrincipal + (double) parsedEndsAt + (double) parsedPriority;
    }
}
