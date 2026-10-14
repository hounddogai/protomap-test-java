package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.text.Text;

/** The record of a capital call quota and its current status. */
public final class CapitalCallQuota {
    private String code;
    private String label;
    private int createdAt;
    private final double ratio;
    private String notes;
    private final String category;
    private CapitalCallQuotaStatus status;

    public CapitalCallQuota(
            String code,
            String label,
            int createdAt,
            double ratio,
            String notes,
            String category,
            CapitalCallQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.ratio = ratio;
        this.notes = notes;
        this.category = category;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCategory() {
        return category;
    }

    public CapitalCallQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallQuotaStatus status) {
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

    public boolean canMoveTo(CapitalCallQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CapitalCallQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) createdAt * ratio * 100.0) / 100.0;
    }

    public CapitalCallQuota copy() {
        return new CapitalCallQuota(code, label, createdAt, ratio, notes, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
