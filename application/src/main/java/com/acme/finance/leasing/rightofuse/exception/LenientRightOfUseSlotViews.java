package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRightOfUseSlotViews {
    private LenientRightOfUseSlotViews() {}

    public static LenientRightOfUseSlotView toLenientRightOfUseSlotView(LenientRightOfUseSlot item) {
        return new LenientRightOfUseSlotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getChannel(), 120),
                Text.truncate(item.getCurrency(), 120),
                Integer.toString(item.getBatchSize()),
                item.getPhone(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRightOfUseSlotView> toLenientRightOfUseSlotViews(List<LenientRightOfUseSlot> items) {
        List<LenientRightOfUseSlotView> views = new ArrayList<>();
        for (LenientRightOfUseSlot item : items) {
            views.add(toLenientRightOfUseSlotView(item));
        }
        return views;
    }

    public static double sumLenientRightOfUseSlotView(LenientRightOfUseSlotView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedCeiling + (double) parsedBatchSize + (double) parsedVersion;
    }
}
