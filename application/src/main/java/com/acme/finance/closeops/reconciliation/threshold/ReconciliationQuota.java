package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;

/** One reconciliation quota, with what the planners need to act on it. */
public final class ReconciliationQuota {
    private final String code;
    private final String label;
    private final String title;
    private String ledgerCode;
    private final double rate;
    private final String segment;
    private int capacity;
    private double exposure;
    private final double budget;
    private final boolean pinned;
    private int createdAt;
    private ReconciliationQuotaStatus status;

    public ReconciliationQuota(
            String code,
            String label,
            String title,
            String ledgerCode,
            double rate,
            String segment,
            int capacity,
            double exposure,
            double budget,
            boolean pinned,
            int createdAt,
            ReconciliationQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.segment = segment;
        this.capacity = capacity;
        this.exposure = exposure;
        this.budget = budget;
        this.pinned = pinned;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ReconciliationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((budget + rate) * 100.0) / 100.0;
    }

    public ReconciliationQuota copy() {
        return new ReconciliationQuota(
                code,
                label,
                title,
                ledgerCode,
                rate,
                segment,
                capacity,
                exposure,
                budget,
                pinned,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
