package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.text.Text;

/** The record of a billing rollup and its current status. */
public final class BillingRollup {
    private String code;
    private String name;
    private final String fiscalPeriod;
    private final double weight;
    private final double threshold;
    private BillingRollupStatus status;

    public BillingRollup(
            String code,
            String name,
            String fiscalPeriod,
            double weight,
            double threshold,
            BillingRollupStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.weight = weight;
        this.threshold = threshold;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getWeight() {
        return weight;
    }

    public double getThreshold() {
        return threshold;
    }

    public BillingRollupStatus getStatus() {
        return status;
    }

    public void setStatus(BillingRollupStatus status) {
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

    public boolean canMoveTo(BillingRollupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BillingRollupStatus.PUBLISHED || next == BillingRollupStatus.RETIRED;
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

    public void moveTo(BillingRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round(threshold * weight * 100.0) / 100.0;
    }

    public BillingRollup copy() {
        return new BillingRollup(code, name, fiscalPeriod, weight, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
