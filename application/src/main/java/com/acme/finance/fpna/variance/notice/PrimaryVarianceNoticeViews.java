package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryVarianceNoticeViews {
    private PrimaryVarianceNoticeViews() {}

    public static PrimaryVarianceNoticeView toPrimaryVarianceNoticeView(PrimaryVarianceNotice item) {
        return new PrimaryVarianceNoticeView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getQuantity()),
                item.getSource(),
                Integer.toString(item.getLimit()),
                item.getGlAccount(),
                item.getLedgerCode(),
                item.getEntityCode(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryVarianceNoticeView> toPrimaryVarianceNoticeViews(List<PrimaryVarianceNotice> items) {
        List<PrimaryVarianceNoticeView> views = new ArrayList<>();
        for (PrimaryVarianceNotice item : items) {
            views.add(toPrimaryVarianceNoticeView(item));
        }
        return views;
    }

    public static double sumPrimaryVarianceNoticeView(PrimaryVarianceNoticeView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedQuantity + (double) parsedLimit;
    }
}
