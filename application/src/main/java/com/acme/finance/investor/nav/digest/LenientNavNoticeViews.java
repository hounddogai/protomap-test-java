package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientNavNoticeViews {
    private LenientNavNoticeViews() {}

    public static LenientNavNoticeView toLenientNavNoticeView(LenientNavNotice item) {
        return new LenientNavNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getSequence()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCapacity()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientNavNoticeView> toLenientNavNoticeViews(List<LenientNavNotice> items) {
        List<LenientNavNoticeView> views = new ArrayList<>();
        for (LenientNavNotice item : items) {
            views.add(toLenientNavNoticeView(item));
        }
        return views;
    }

    public static double sumLenientNavNoticeView(LenientNavNoticeView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return parsedInterestRate + (double) parsedSequence + parsedMinimum;
    }
}
