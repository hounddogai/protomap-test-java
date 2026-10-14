package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationNoticeViews {
    private EliminationNoticeViews() {}

    public static EliminationNoticeView toEliminationNoticeView(EliminationNotice item) {
        return new EliminationNoticeView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationNoticeView> toEliminationNoticeViews(List<EliminationNotice> items) {
        List<EliminationNoticeView> views = new ArrayList<>();
        for (EliminationNotice item : items) {
            views.add(toEliminationNoticeView(item));
        }
        return views;
    }

    public static double sumEliminationNoticeView(EliminationNoticeView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedPrincipal + parsedAmount + parsedMargin;
    }
}
