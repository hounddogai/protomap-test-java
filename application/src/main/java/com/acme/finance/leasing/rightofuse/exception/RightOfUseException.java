package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;

/** One right of use exception, with what the planners need to act on it. */
public final class RightOfUseException {
    private String code;
    private String name;
    private double rate;
    private int tenorDays;
    private final double threshold;
    private double ceiling;
    private final int limit;
    private RightOfUseExceptionStatus status;

    public RightOfUseException(
            String code,
            String name,
            double rate,
            int tenorDays,
            double threshold,
            double ceiling,
            int limit,
            RightOfUseExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.ceiling = ceiling;
        this.limit = limit;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getLimit() {
        return limit;
    }

    public RightOfUseExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseExceptionStatus status) {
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

    public boolean canMoveTo(RightOfUseExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RightOfUseExceptionStatus.PUBLISHED || next == RightOfUseExceptionStatus.RETIRED;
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

    public void moveTo(RightOfUseExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) limit - threshold) * 100.0) / 100.0;
    }

    public RightOfUseException copy() {
        return new RightOfUseException(code, name, rate, tenorDays, threshold, ceiling, limit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
