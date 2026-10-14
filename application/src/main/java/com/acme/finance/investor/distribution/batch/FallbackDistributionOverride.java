package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;

/** A fallback distribution override. Its code is unique within a tenant. */
public final class FallbackDistributionOverride {
    private final String code;
    private final String title;
    private final double ceiling;
    private int endsAt;
    private final int tenorDays;
    private final double fxRate;
    private final int windowDays;
    private final int startsAt;
    private final String fiscalPeriod;
    private final int sequence;
    private final String notes;
    private FallbackDistributionOverrideStatus status;

    public FallbackDistributionOverride(
            String code,
            String title,
            double ceiling,
            int endsAt,
            int tenorDays,
            double fxRate,
            int windowDays,
            int startsAt,
            String fiscalPeriod,
            int sequence,
            String notes,
            FallbackDistributionOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public String getNotes() {
        return notes;
    }

    public FallbackDistributionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDistributionOverrideStatus status) {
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

    public boolean canMoveTo(FallbackDistributionOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FallbackDistributionOverrideStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(FallbackDistributionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback distribution override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netValue() {
        return Math.round((ceiling + (double) sequence) * 100.0) / 100.0;
    }

    public FallbackDistributionOverride copy() {
        return new FallbackDistributionOverride(
                code,
                title,
                ceiling,
                endsAt,
                tenorDays,
                fxRate,
                windowDays,
                startsAt,
                fiscalPeriod,
                sequence,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
