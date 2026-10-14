package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSweepNoticeViews {
    private PendingSweepNoticeViews() {}

    public static PendingSweepNoticeView toPendingSweepNoticeView(PendingSweepNotice item) {
        return new PendingSweepNoticeView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Text.truncate(item.getPhone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingSweepNoticeView> toPendingSweepNoticeViews(List<PendingSweepNotice> items) {
        List<PendingSweepNoticeView> views = new ArrayList<>();
        for (PendingSweepNotice item : items) {
            views.add(toPendingSweepNoticeView(item));
        }
        return views;
    }

    public static double sumPendingSweepNoticeView(PendingSweepNoticeView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedFloorValue;
    }
}
