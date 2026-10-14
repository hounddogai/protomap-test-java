package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.text.Text;

/** One fallback tax return audit, with what the planners need to act on it. */
public final class FallbackTaxReturnAudit {
    private final String code;
    private final String title;
    private final double amount;
    private final String source;
    private int startsAt;
    private final int createdAt;
    private final int priority;
    private FallbackTaxReturnAuditStatus status;

    public FallbackTaxReturnAudit(
            String code,
            String title,
            double amount,
            String source,
            int startsAt,
            int createdAt,
            int priority,
            FallbackTaxReturnAuditStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.source = source;
        this.startsAt = startsAt;
        this.createdAt = createdAt;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getPriority() {
        return priority;
    }

    public FallbackTaxReturnAuditStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTaxReturnAuditStatus status) {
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

    public boolean canMoveTo(FallbackTaxReturnAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FallbackTaxReturnAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback tax return audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) createdAt - (double) startsAt) * 100.0) / 100.0;
    }

    public FallbackTaxReturnAudit copy() {
        return new FallbackTaxReturnAudit(code, title, amount, source, startsAt, createdAt, priority, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
