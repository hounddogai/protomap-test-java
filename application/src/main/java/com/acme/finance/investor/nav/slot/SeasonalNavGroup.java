package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;

/** A seasonal nav group as the nav team keeps it. */
public final class SeasonalNavGroup {
    private final String code;
    private final String title;
    private int revision;
    private final int durationMinutes;
    private int limit;
    private final double floorValue;
    private final String description;
    private final double interestRate;
    private String source;
    private final String externalRef;
    private SeasonalNavGroupStatus status;

    public SeasonalNavGroup(
            String code,
            String title,
            int revision,
            int durationMinutes,
            int limit,
            double floorValue,
            String description,
            double interestRate,
            String source,
            String externalRef,
            SeasonalNavGroupStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.limit = limit;
        this.floorValue = floorValue;
        this.description = description;
        this.interestRate = interestRate;
        this.source = source;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getDescription() {
        return description;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public SeasonalNavGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNavGroupStatus status) {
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

    public boolean canMoveTo(SeasonalNavGroupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalNavGroupStatus.READY || next == SeasonalNavGroupStatus.DRAINING;
            }
            case WARMING -> {
                return next == SeasonalNavGroupStatus.STOPPED;
            }
            case READY -> {
                return next == SeasonalNavGroupStatus.DRAINING || next == SeasonalNavGroupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == SeasonalNavGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNavGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nav group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(floorValue * interestRate * 100.0) / 100.0;
    }

    public SeasonalNavGroup copy() {
        return new SeasonalNavGroup(
                code,
                title,
                revision,
                durationMinutes,
                limit,
                floorValue,
                description,
                interestRate,
                source,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
