package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalMappingViews {
    private JournalMappingViews() {}

    public static JournalMappingView toJournalMappingView(JournalMapping item) {
        return new JournalMappingView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getPhone(),
                Text.truncate(item.getChannel(), 64),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getOwnerId(), 64),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalMappingView> toJournalMappingViews(List<JournalMapping> items) {
        List<JournalMappingView> views = new ArrayList<>();
        for (JournalMapping item : items) {
            views.add(toJournalMappingView(item));
        }
        return views;
    }

    public static double sumJournalMappingView(JournalMappingView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedLimit + parsedInterestRate + (double) parsedGraceDays;
    }
}
