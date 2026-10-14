package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineNoticeViews {
    private CreditLineNoticeViews() {}

    public static CreditLineNoticeView toCreditLineNoticeView(CreditLineNotice item) {
        return new CreditLineNoticeView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getDescription(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCounterparty(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineNoticeView> toCreditLineNoticeViews(List<CreditLineNotice> items) {
        List<CreditLineNoticeView> views = new ArrayList<>();
        for (CreditLineNotice item : items) {
            views.add(toCreditLineNoticeView(item));
        }
        return views;
    }

    public static double sumCreditLineNoticeView(CreditLineNoticeView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedRate + (double) parsedTenorDays + (double) parsedRetries;
    }
}
