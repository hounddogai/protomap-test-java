package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredContractCycleViews {
    private TieredContractCycleViews() {}

    public static TieredContractCycleView toTieredContractCycleView(TieredContractCycle item) {
        return new TieredContractCycleView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                item.getDescription(),
                String.valueOf(item.isArchived()),
                item.getCostCenter(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredContractCycleView> toTieredContractCycleViews(List<TieredContractCycle> items) {
        List<TieredContractCycleView> views = new ArrayList<>();
        for (TieredContractCycle item : items) {
            views.add(toTieredContractCycleView(item));
        }
        return views;
    }

    public static double sumTieredContractCycleView(TieredContractCycleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
