package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;

/** A capped withholding bundle as the withholding team keeps it. */
public final class CappedWithholdingBundle {
    private final String code;
    private final String label;
    private int durationMinutes;
    private final int valueDate;
    private final boolean pinned;
    private final double taxRate;
    private String timezone;
    private String source;
    private CappedWithholdingBundleStatus status;

    public CappedWithholdingBundle(
            String code,
            String label,
            int durationMinutes,
            int valueDate,
            boolean pinned,
            double taxRate,
            String timezone,
            String source,
            CappedWithholdingBundleStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.taxRate = taxRate;
        this.timezone = timezone;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public CappedWithholdingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedWithholdingBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedWithholdingBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CappedWithholdingBundleStatus.REOPENED || next == CappedWithholdingBundleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CappedWithholdingBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedWithholdingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped withholding bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped withholding bundle", code);
    }

    public double weightedTotal() {
        return Math.round(((double) durationMinutes - taxRate) * 100.0) / 100.0;
    }

    public CappedWithholdingBundle copy() {
        return new CappedWithholdingBundle(
                code,
                label,
                durationMinutes,
                valueDate,
                pinned,
                taxRate,
                timezone,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
