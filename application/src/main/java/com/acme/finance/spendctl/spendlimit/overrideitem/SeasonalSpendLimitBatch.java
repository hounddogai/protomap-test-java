package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One seasonal spend limit batch, with what the planners need to act on it. */
public final class SeasonalSpendLimitBatch {
    private final String code;
    private final String label;
    private final Map<String, String> attributes;
    private final String notes;
    private final double floorValue;
    private final String locale;
    private final double ratio;
    private SeasonalSpendLimitBatchStatus status;

    public SeasonalSpendLimitBatch(
            String code,
            String label,
            Map<String, String> attributes,
            String notes,
            double floorValue,
            String locale,
            double ratio,
            SeasonalSpendLimitBatchStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.notes = notes;
        this.floorValue = floorValue;
        this.locale = locale;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getNotes() {
        return notes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public double getRatio() {
        return ratio;
    }

    public SeasonalSpendLimitBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalSpendLimitBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalSpendLimitBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SeasonalSpendLimitBatchStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalSpendLimitBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal spend limit batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netExposure() {
        return Math.round(floorValue * ratio * 100.0) / 100.0;
    }

    public SeasonalSpendLimitBatch copy() {
        return new SeasonalSpendLimitBatch(code, label, attributes, notes, floorValue, locale, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
