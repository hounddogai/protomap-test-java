package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;

/** One headcount plan batch, with what the planners need to act on it. */
public final class HeadcountPlanBatch {
    private final String code;
    private final String label;
    private final double taxRate;
    private final int windowDays;
    private final String notes;
    private final int retries;
    private HeadcountPlanBatchStatus status;

    public HeadcountPlanBatch(
            String code,
            String label,
            double taxRate,
            int windowDays,
            String notes,
            int retries,
            HeadcountPlanBatchStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.windowDays = windowDays;
        this.notes = notes;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getNotes() {
        return notes;
    }

    public int getRetries() {
        return retries;
    }

    public HeadcountPlanBatchStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanBatchStatus next) {
        switch (status) {
            case CREATED -> {
                return next == HeadcountPlanBatchStatus.VALIDATED || next == HeadcountPlanBatchStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == HeadcountPlanBatchStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round((double) windowDays * (double) retries * 100.0) / 100.0;
    }

    public HeadcountPlanBatch copy() {
        return new HeadcountPlanBatch(code, label, taxRate, windowDays, notes, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
