package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;

/** One rating exception, with what the planners need to act on it. */
public final class RatingException {
    private String code;
    private final String name;
    private int graceDays;
    private int limit;
    private final boolean archived;
    private int startsAt;
    private String costCenter;
    private double principal;
    private final double threshold;
    private String unit;
    private RatingExceptionStatus status;

    public RatingException(
            String code,
            String name,
            int graceDays,
            int limit,
            boolean archived,
            int startsAt,
            String costCenter,
            double principal,
            double threshold,
            String unit,
            RatingExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.limit = limit;
        this.archived = archived;
        this.startsAt = startsAt;
        this.costCenter = costCenter;
        this.principal = principal;
        this.threshold = threshold;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public RatingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RatingExceptionStatus status) {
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

    public boolean canMoveTo(RatingExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RatingExceptionStatus.RESOLVED || next == RatingExceptionStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RatingExceptionStatus.ARCHIVED;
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
                return next == RatingExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RatingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) graceDays + threshold) * 100.0) / 100.0;
    }

    public RatingException copy() {
        return new RatingException(
                code,
                name,
                graceDays,
                limit,
                archived,
                startsAt,
                costCenter,
                principal,
                threshold,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
