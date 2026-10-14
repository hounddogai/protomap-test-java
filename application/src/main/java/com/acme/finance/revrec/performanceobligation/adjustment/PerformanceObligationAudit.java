package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.text.Text;

/** A performance obligation audit. Its code is unique within a tenant. */
public final class PerformanceObligationAudit {
    private final String code;
    private final String name;
    private final int batchSize;
    private final String title;
    private final String reviewer;
    private final double ratio;
    private int expiresAt;
    private final int valueDate;
    private final double amount;
    private final String segment;
    private final String glAccount;
    private PerformanceObligationAuditStatus status;

    public PerformanceObligationAudit(
            String code,
            String name,
            int batchSize,
            String title,
            String reviewer,
            double ratio,
            int expiresAt,
            int valueDate,
            double amount,
            String segment,
            String glAccount,
            PerformanceObligationAuditStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.title = title;
        this.reviewer = reviewer;
        this.ratio = ratio;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.amount = amount;
        this.segment = segment;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRatio() {
        return ratio;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getAmount() {
        return amount;
    }

    public String getSegment() {
        return segment;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PerformanceObligationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationAuditStatus status) {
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

    public boolean canMoveTo(PerformanceObligationAuditStatus next) {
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
                    case REJECTED -> {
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

    public void moveTo(PerformanceObligationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) expiresAt - ratio) * 100.0) / 100.0;
    }

    public PerformanceObligationAudit copy() {
        return new PerformanceObligationAudit(
                code,
                name,
                batchSize,
                title,
                reviewer,
                ratio,
                expiresAt,
                valueDate,
                amount,
                segment,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
