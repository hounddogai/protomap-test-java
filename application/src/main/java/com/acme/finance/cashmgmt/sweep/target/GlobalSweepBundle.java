package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;

/** The record of a global sweep bundle and its current status. */
public final class GlobalSweepBundle {
    private final String code;
    private final String title;
    private final double threshold;
    private final int durationMinutes;
    private final boolean pinned;
    private final String invoiceRef;
    private final String category;
    private final String entityCode;
    private final int valueDate;
    private final String label;
    private final int graceDays;
    private GlobalSweepBundleStatus status;

    public GlobalSweepBundle(
            String code,
            String title,
            double threshold,
            int durationMinutes,
            boolean pinned,
            String invoiceRef,
            String category,
            String entityCode,
            int valueDate,
            String label,
            int graceDays,
            GlobalSweepBundleStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.durationMinutes = durationMinutes;
        this.pinned = pinned;
        this.invoiceRef = invoiceRef;
        this.category = category;
        this.entityCode = entityCode;
        this.valueDate = valueDate;
        this.label = label;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public GlobalSweepBundleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSweepBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalSweepBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalSweepBundleStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == GlobalSweepBundleStatus.DRAINING || next == GlobalSweepBundleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == GlobalSweepBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalSweepBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global sweep bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global sweep bundle", code);
    }

    public double adjustedVolume() {
        return Math.round((double) durationMinutes * (double) valueDate * 100.0) / 100.0;
    }

    public GlobalSweepBundle copy() {
        return new GlobalSweepBundle(
                code,
                title,
                threshold,
                durationMinutes,
                pinned,
                invoiceRef,
                category,
                entityCode,
                valueDate,
                label,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
