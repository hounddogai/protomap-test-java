package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.text.Text;

/** A adaptive payment schedule score as the payment schedule team keeps it. */
public final class AdaptivePaymentScheduleScore {
    private final String code;
    private String title;
    private final boolean archived;
    private int durationMinutes;
    private int version;
    private AdaptivePaymentScheduleScoreStatus status;

    public AdaptivePaymentScheduleScore(
            String code,
            String title,
            boolean archived,
            int durationMinutes,
            int version,
            AdaptivePaymentScheduleScoreStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.durationMinutes = durationMinutes;
        this.version = version;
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

    public boolean isArchived() {
        return archived;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AdaptivePaymentScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePaymentScheduleScoreStatus status) {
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

    public boolean canMoveTo(AdaptivePaymentScheduleScoreStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AdaptivePaymentScheduleScoreStatus.PUBLISHED || next == AdaptivePaymentScheduleScoreStatus.RETIRED;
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

    public void moveTo(AdaptivePaymentScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive payment schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "adaptive payment schedule score", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) version + (double) durationMinutes) * 100.0) / 100.0;
    }

    public AdaptivePaymentScheduleScore copy() {
        return new AdaptivePaymentScheduleScore(code, title, archived, durationMinutes, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
