package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingNoticeViews {
    private FilingNoticeViews() {}

    public static FilingNoticeView toFilingNoticeView(FilingNotice item) {
        return new FilingNoticeView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                item.getChannel(),
                Text.truncate(item.getCategory(), 80),
                Integer.toString(item.getBookingDate()),
                item.getSource(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingNoticeView> toFilingNoticeViews(List<FilingNotice> items) {
        List<FilingNoticeView> views = new ArrayList<>();
        for (FilingNotice item : items) {
            views.add(toFilingNoticeView(item));
        }
        return views;
    }

    public static double sumFilingNoticeView(FilingNoticeView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedStartsAt + (double) parsedBookingDate;
    }
}
