package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;

/** A manual deferral forecast as the deferral team keeps it. */
public final class ManualDeferralForecast {
    private String code;
    private String label;
    private final int tenorDays;
    private final boolean archived;
    private final double fxRate;
    private int startsAt;
    private final String reviewer;
    private final double margin;
    private ManualDeferralForecastStatus status;

    public ManualDeferralForecast(
            String code,
            String label,
            int tenorDays,
            boolean archived,
            double fxRate,
            int startsAt,
            String reviewer,
            double margin,
            ManualDeferralForecastStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.archived = archived;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.reviewer = reviewer;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public ManualDeferralForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ManualDeferralForecastStatus status) {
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

    public boolean canMoveTo(ManualDeferralForecastStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ManualDeferralForecastStatus.RUNNING || next == ManualDeferralForecastStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualDeferralForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual deferral forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round((double) startsAt * margin * 100.0) / 100.0;
    }

    public ManualDeferralForecast copy() {
        return new ManualDeferralForecast(code, label, tenorDays, archived, fxRate, startsAt, reviewer, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
