package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a period close profile and its current status. */
public final class PeriodCloseProfile {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private final boolean active;
    private final double rate;
    private int revision;
    private final int durationMinutes;
    private final String externalRef;
    private final double budget;
    private final boolean archived;
    private final String timezone;
    private PeriodCloseProfileStatus status;

    public PeriodCloseProfile(
            String code,
            String title,
            String fiscalPeriod,
            boolean active,
            double rate,
            int revision,
            int durationMinutes,
            String externalRef,
            double budget,
            boolean archived,
            String timezone,
            PeriodCloseProfileStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.rate = rate;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.externalRef = externalRef;
        this.budget = budget;
        this.archived = archived;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public double getRate() {
        return rate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTimezone() {
        return timezone;
    }

    public PeriodCloseProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseProfileStatus status) {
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

    public boolean canMoveTo(PeriodCloseProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PeriodCloseProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "period close profile", code);
    }

    public double adjustedLoad() {
        return Math.round((budget + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PeriodCloseProfile copy() {
        return new PeriodCloseProfile(
                code,
                title,
                fiscalPeriod,
                active,
                rate,
                revision,
                durationMinutes,
                externalRef,
                budget,
                archived,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
