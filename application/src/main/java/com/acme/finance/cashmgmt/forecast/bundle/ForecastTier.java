package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;

/** A forecast tier. Its code is unique within a tenant. */
public final class ForecastTier {
    private final String code;
    private String title;
    private int createdAt;
    private final String ledgerCode;
    private final String summary;
    private final double score;
    private final String externalRef;
    private final int durationMinutes;
    private final boolean visible;
    private ForecastTierStatus status;

    public ForecastTier(
            String code,
            String title,
            int createdAt,
            String ledgerCode,
            String summary,
            double score,
            String externalRef,
            int durationMinutes,
            boolean visible,
            ForecastTierStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.ledgerCode = ledgerCode;
        this.summary = summary;
        this.score = score;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.visible = visible;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSummary() {
        return summary;
    }

    public double getScore() {
        return score;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isVisible() {
        return visible;
    }

    public ForecastTierStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastTierStatus status) {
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

    public boolean canMoveTo(ForecastTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ForecastTierStatus.APPROVED || next == ForecastTierStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ForecastTierStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ForecastTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ForecastTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "forecast tier", code);
    }

    public double effectiveLoad() {
        return Math.round((double) durationMinutes * score * 100.0) / 100.0;
    }

    public ForecastTier copy() {
        return new ForecastTier(
                code,
                title,
                createdAt,
                ledgerCode,
                summary,
                score,
                externalRef,
                durationMinutes,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
