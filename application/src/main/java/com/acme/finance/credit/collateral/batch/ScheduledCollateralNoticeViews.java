package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledCollateralNoticeViews {
    private ScheduledCollateralNoticeViews() {}

    public static ScheduledCollateralNoticeView toScheduledCollateralNoticeView(ScheduledCollateralNotice item) {
        return new ScheduledCollateralNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getReviewer(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledCollateralNoticeView> toScheduledCollateralNoticeViews(List<ScheduledCollateralNotice> items) {
        List<ScheduledCollateralNoticeView> views = new ArrayList<>();
        for (ScheduledCollateralNotice item : items) {
            views.add(toScheduledCollateralNoticeView(item));
        }
        return views;
    }

    public static double sumScheduledCollateralNoticeView(ScheduledCollateralNoticeView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedVersion + (double) parsedUpdatedAt;
    }
}
