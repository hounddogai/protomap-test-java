package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.text.Text;

/** One period close threshold, with what the planners need to act on it. */
public final class PeriodCloseThreshold {
    private String code;
    private String title;
    private String entityCode;
    private String currency;
    private int expiresAt;
    private final int endsAt;
    private final double fxRate;
    private final int windowDays;
    private final String glAccount;
    private PeriodCloseThresholdStatus status;

    public PeriodCloseThreshold(
            String code,
            String title,
            String entityCode,
            String currency,
            int expiresAt,
            int endsAt,
            double fxRate,
            int windowDays,
            String glAccount,
            PeriodCloseThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.currency = currency;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PeriodCloseThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodCloseThresholdStatus.IN_REVIEW || next == PeriodCloseThresholdStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PeriodCloseThresholdStatus.REOPENED || next == PeriodCloseThresholdStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PeriodCloseThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays + (double) endsAt) * 100.0) / 100.0;
    }

    public PeriodCloseThreshold copy() {
        return new PeriodCloseThreshold(
                code,
                title,
                entityCode,
                currency,
                expiresAt,
                endsAt,
                fxRate,
                windowDays,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
