package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;

/** A pending consolidation draft. Its code is unique within a tenant. */
public final class PendingConsolidationDraft {
    private String code;
    private final String label;
    private final int limit;
    private double ceiling;
    private double rate;
    private int createdAt;
    private final int capacity;
    private PendingConsolidationDraftStatus status;

    public PendingConsolidationDraft(
            String code,
            String label,
            int limit,
            double ceiling,
            double rate,
            int createdAt,
            int capacity,
            PendingConsolidationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.ceiling = ceiling;
        this.rate = rate;
        this.createdAt = createdAt;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public PendingConsolidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingConsolidationDraftStatus status) {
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

    public boolean canMoveTo(PendingConsolidationDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingConsolidationDraftStatus.VALIDATED || next == PendingConsolidationDraftStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PendingConsolidationDraftStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingConsolidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending consolidation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round((double) createdAt * ceiling * 100.0) / 100.0;
    }

    public PendingConsolidationDraft copy() {
        return new PendingConsolidationDraft(code, label, limit, ceiling, rate, createdAt, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
