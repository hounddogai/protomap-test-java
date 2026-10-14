package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnNoticeViews {
    private StatutoryReturnNoticeViews() {}

    public static StatutoryReturnNoticeView toStatutoryReturnNoticeView(StatutoryReturnNotice item) {
        return new StatutoryReturnNoticeView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getLedgerCode(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnNoticeView> toStatutoryReturnNoticeViews(List<StatutoryReturnNotice> items) {
        List<StatutoryReturnNoticeView> views = new ArrayList<>();
        for (StatutoryReturnNotice item : items) {
            views.add(toStatutoryReturnNoticeView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnNoticeView(StatutoryReturnNoticeView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedInterestRate + (double) parsedExpiresAt + parsedRate;
    }
}
