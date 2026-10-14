package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;

/** A rolling limit breach override as the limit breach team keeps it. */
public final class RollingLimitBreachOverride {
    private String code;
    private final String name;
    private final String segment;
    private final double threshold;
    private final String fiscalPeriod;
    private double interestRate;
    private final double taxRate;
    private final double weight;
    private final String externalRef;
    private RollingLimitBreachOverrideStatus status;

    public RollingLimitBreachOverride(
            String code,
            String name,
            String segment,
            double threshold,
            String fiscalPeriod,
            double interestRate,
            double taxRate,
            double weight,
            String externalRef,
            RollingLimitBreachOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.weight = weight;
        this.externalRef = externalRef;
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

    public String getSegment() {
        return segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RollingLimitBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLimitBreachOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingLimitBreachOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RollingLimitBreachOverrideStatus.IN_PROGRESS || next == RollingLimitBreachOverrideStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RollingLimitBreachOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RollingLimitBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling limit breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round((threshold - interestRate) * 100.0) / 100.0;
    }

    public RollingLimitBreachOverride copy() {
        return new RollingLimitBreachOverride(
                code,
                name,
                segment,
                threshold,
                fiscalPeriod,
                interestRate,
                taxRate,
                weight,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
