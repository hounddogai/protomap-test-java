package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A variance item as the variance team keeps it. */
public final class VarianceItem {
    private final String code;
    private final String label;
    private final double ratio;
    private final int windowDays;
    private final List<String> tags;
    private final String currency;
    private final double margin;
    private VarianceItemStatus status;

    public VarianceItem(
            String code,
            String label,
            double ratio,
            int windowDays,
            List<String> tags,
            String currency,
            double margin,
            VarianceItemStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.tags = tags;
        this.currency = currency;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMargin() {
        return margin;
    }

    public VarianceItemStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceItemStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == VarianceItemStatus.SUSPENDED || next == VarianceItemStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == VarianceItemStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VarianceItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "variance item", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(ratio * (double) windowDays * 100.0) / 100.0;
    }

    public VarianceItem copy() {
        return new VarianceItem(code, label, ratio, windowDays, tags, currency, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
