package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.text.Text;

/** One rating quota, with what the planners need to act on it. */
public final class RatingQuota {
    private final String code;
    private final String title;
    private final int priority;
    private final String glAccount;
    private final double fxRate;
    private RatingQuotaStatus status;

    public RatingQuota(
            String code,
            String title,
            int priority,
            String glAccount,
            double fxRate,
            RatingQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.glAccount = glAccount;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RatingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RatingQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RatingQuotaStatus.READY || next == RatingQuotaStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round(fxRate * (double) priority * 100.0) / 100.0;
    }

    public RatingQuota copy() {
        return new RatingQuota(code, title, priority, glAccount, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
