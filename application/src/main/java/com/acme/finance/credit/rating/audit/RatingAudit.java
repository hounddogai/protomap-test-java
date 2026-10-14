package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;

/** A rating audit. Its code is unique within a tenant. */
public final class RatingAudit {
    private final String code;
    private final String title;
    private final String externalRef;
    private int expiresAt;
    private final int graceDays;
    private final String costCenter;
    private final double ceiling;
    private final int limit;
    private RatingAuditStatus status;

    public RatingAudit(
            String code,
            String title,
            String externalRef,
            int expiresAt,
            int graceDays,
            String costCenter,
            double ceiling,
            int limit,
            RatingAuditStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.expiresAt = expiresAt;
        this.graceDays = graceDays;
        this.costCenter = costCenter;
        this.ceiling = ceiling;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getLimit() {
        return limit;
    }

    public RatingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RatingAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RatingAuditStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) expiresAt * (double) graceDays * 100.0) / 100.0;
    }

    public RatingAudit copy() {
        return new RatingAudit(code, title, externalRef, expiresAt, graceDays, costCenter, ceiling, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
