package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;

/** A consolidation bundle. Its code is unique within a tenant. */
public final class ConsolidationBundle {
    private final String code;
    private String title;
    private int updatedAt;
    private int retries;
    private final int tenorDays;
    private final int durationMinutes;
    private String segment;
    private final double threshold;
    private final int graceDays;
    private final int valueDate;
    private ConsolidationBundleStatus status;

    public ConsolidationBundle(
            String code,
            String title,
            int updatedAt,
            int retries,
            int tenorDays,
            int durationMinutes,
            String segment,
            double threshold,
            int graceDays,
            int valueDate,
            ConsolidationBundleStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.threshold = threshold;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ConsolidationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ConsolidationBundleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) valueDate - (double) tenorDays) * 100.0) / 100.0;
    }

    public ConsolidationBundle copy() {
        return new ConsolidationBundle(
                code,
                title,
                updatedAt,
                retries,
                tenorDays,
                durationMinutes,
                segment,
                threshold,
                graceDays,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
