package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.text.Text;

/** A seasonal nav mapping. Its code is unique within a tenant. */
public final class SeasonalNavMapping {
    private String code;
    private String title;
    private final int tenorDays;
    private String entityCode;
    private int startsAt;
    private SeasonalNavMappingStatus status;

    public SeasonalNavMapping(
            String code,
            String title,
            int tenorDays,
            String entityCode,
            int startsAt,
            SeasonalNavMappingStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.startsAt = startsAt;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public SeasonalNavMappingStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNavMappingStatus status) {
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

    public boolean canMoveTo(SeasonalNavMappingStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalNavMappingStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SeasonalNavMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNavMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nav mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal nav mapping", code);
    }

    public double adjustedValue() {
        return Math.round(((double) tenorDays - (double) startsAt) * 100.0) / 100.0;
    }

    public SeasonalNavMapping copy() {
        return new SeasonalNavMapping(code, title, tenorDays, entityCode, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
