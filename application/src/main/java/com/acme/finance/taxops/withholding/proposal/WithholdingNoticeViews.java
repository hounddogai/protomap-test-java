package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingNoticeViews {
    private WithholdingNoticeViews() {}

    public static WithholdingNoticeView toWithholdingNoticeView(WithholdingNotice item) {
        return new WithholdingNoticeView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getSummary(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getEntityCode(), 40),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingNoticeView> toWithholdingNoticeViews(List<WithholdingNotice> items) {
        List<WithholdingNoticeView> views = new ArrayList<>();
        for (WithholdingNotice item : items) {
            views.add(toWithholdingNoticeView(item));
        }
        return views;
    }

    public static double sumWithholdingNoticeView(WithholdingNoticeView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedRetries;
    }
}
