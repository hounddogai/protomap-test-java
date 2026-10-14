package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;

/** A fund tier as the fund team keeps it. */
public final class FundTier {
    private final String code;
    private final String title;
    private String segment;
    private final int tenorDays;
    private final double exposure;
    private double ceiling;
    private String name;
    private final int quantity;
    private final int durationMinutes;
    private final double minimum;
    private final int attempts;
    private FundTierStatus status;

    public FundTier(
            String code,
            String title,
            String segment,
            int tenorDays,
            double exposure,
            double ceiling,
            String name,
            int quantity,
            int durationMinutes,
            double minimum,
            int attempts,
            FundTierStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.tenorDays = tenorDays;
        this.exposure = exposure;
        this.ceiling = ceiling;
        this.name = name;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.minimum = minimum;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getAttempts() {
        return attempts;
    }

    public FundTierStatus getStatus() {
        return status;
    }

    public void setStatus(FundTierStatus status) {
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

    public boolean canMoveTo(FundTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FundTierStatus.DONE || next == FundTierStatus.FAILED;
            }
            case RUNNING -> {
                return next == FundTierStatus.DONE;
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

    public void moveTo(FundTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((exposure + (double) quantity) * 100.0) / 100.0;
    }

    public FundTier copy() {
        return new FundTier(
                code,
                title,
                segment,
                tenorDays,
                exposure,
                ceiling,
                name,
                quantity,
                durationMinutes,
                minimum,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
