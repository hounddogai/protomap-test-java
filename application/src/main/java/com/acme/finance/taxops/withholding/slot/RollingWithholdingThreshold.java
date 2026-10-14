package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;

/** The record of a rolling withholding threshold and its current status. */
public final class RollingWithholdingThreshold {
    private final String code;
    private final String name;
    private final String country;
    private final int tenorDays;
    private final String channel;
    private final String category;
    private final double amount;
    private final double margin;
    private final double fxRate;
    private RollingWithholdingThresholdStatus status;

    public RollingWithholdingThreshold(
            String code,
            String name,
            String country,
            int tenorDays,
            String channel,
            String category,
            double amount,
            double margin,
            double fxRate,
            RollingWithholdingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.category = category;
        this.amount = amount;
        this.margin = margin;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public double getMargin() {
        return margin;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RollingWithholdingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingWithholdingThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingWithholdingThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RollingWithholdingThresholdStatus.REJECTED;
            }
            case REJECTED -> {
                return next == RollingWithholdingThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingWithholdingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling withholding threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling withholding threshold", code);
    }

    public double projectedTotal() {
        return Math.round(((double) tenorDays + amount) * 100.0) / 100.0;
    }

    public RollingWithholdingThreshold copy() {
        return new RollingWithholdingThreshold(
                code,
                name,
                country,
                tenorDays,
                channel,
                category,
                amount,
                margin,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
