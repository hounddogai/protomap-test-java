package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;

/** One capped exposure budget, with what the planners need to act on it. */
public final class CappedExposureBudget {
    private final String code;
    private final String title;
    private final int durationMinutes;
    private int createdAt;
    private final int updatedAt;
    private CappedExposureBudgetStatus status;

    public CappedExposureBudget(
            String code,
            String title,
            int durationMinutes,
            int createdAt,
            int updatedAt,
            CappedExposureBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public CappedExposureBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CappedExposureBudgetStatus status) {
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

    public boolean canMoveTo(CappedExposureBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedExposureBudgetStatus.APPROVED || next == CappedExposureBudgetStatus.REJECTED;
            }
            case APPROVED -> {
                return next == CappedExposureBudgetStatus.REJECTED;
            }
            case REJECTED -> {
                return next == CappedExposureBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedExposureBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped exposure budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capped exposure budget", code);
    }

    public double weightedTotal() {
        return Math.round((double) updatedAt * (double) durationMinutes * 100.0) / 100.0;
    }

    public CappedExposureBudget copy() {
        return new CappedExposureBudget(code, title, durationMinutes, createdAt, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
