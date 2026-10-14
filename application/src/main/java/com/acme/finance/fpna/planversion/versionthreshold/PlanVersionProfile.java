package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;

/** One plan version profile, with what the planners need to act on it. */
public final class PlanVersionProfile {
    private String code;
    private final String title;
    private final boolean archived;
    private String currency;
    private final double rate;
    private final double ceiling;
    private PlanVersionProfileStatus status;

    public PlanVersionProfile(
            String code,
            String title,
            boolean archived,
            String currency,
            double rate,
            double ceiling,
            PlanVersionProfileStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.currency = currency;
        this.rate = rate;
        this.ceiling = ceiling;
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

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRate() {
        return rate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PlanVersionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionProfileStatus status) {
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

    public boolean canMoveTo(PlanVersionProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PlanVersionProfileStatus.PENDING;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "plan version profile", code);
    }

    public double netVolume() {
        return Math.round((rate - ceiling) * 100.0) / 100.0;
    }

    public PlanVersionProfile copy() {
        return new PlanVersionProfile(code, title, archived, currency, rate, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
