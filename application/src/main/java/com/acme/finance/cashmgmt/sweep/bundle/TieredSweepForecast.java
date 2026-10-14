package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.text.Text;

/** A tiered sweep forecast as the sweep team keeps it. */
public final class TieredSweepForecast {
    private final String code;
    private final String title;
    private final double taxRate;
    private final double weight;
    private final double margin;
    private int revision;
    private final int graceDays;
    private TieredSweepForecastStatus status;

    public TieredSweepForecast(
            String code,
            String title,
            double taxRate,
            double weight,
            double margin,
            int revision,
            int graceDays,
            TieredSweepForecastStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.weight = weight;
        this.margin = margin;
        this.revision = revision;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public double getMargin() {
        return margin;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public TieredSweepForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSweepForecastStatus status) {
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

    public boolean canMoveTo(TieredSweepForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredSweepForecastStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TieredSweepForecastStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == TieredSweepForecastStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredSweepForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered sweep forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered sweep forecast", code);
    }

    public double effectiveTotal() {
        return Math.round((margin - (double) graceDays) * 100.0) / 100.0;
    }

    public TieredSweepForecast copy() {
        return new TieredSweepForecast(code, title, taxRate, weight, margin, revision, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
