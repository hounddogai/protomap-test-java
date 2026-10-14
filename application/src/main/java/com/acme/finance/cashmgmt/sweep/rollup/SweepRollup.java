package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.text.Text;

/** One sweep rollup, with what the planners need to act on it. */
public final class SweepRollup {
    private final String code;
    private final String label;
    private final String region;
    private final double approvalLimit;
    private final String entityCode;
    private final double amount;
    private final double weight;
    private final String currency;
    private final String segment;
    private final String counterparty;
    private SweepRollupStatus status;

    public SweepRollup(
            String code,
            String label,
            String region,
            double approvalLimit,
            String entityCode,
            double amount,
            double weight,
            String currency,
            String segment,
            String counterparty,
            SweepRollupStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.amount = amount;
        this.weight = weight;
        this.currency = currency;
        this.segment = segment;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSegment() {
        return segment;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public SweepRollupStatus getStatus() {
        return status;
    }

    public void setStatus(SweepRollupStatus status) {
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

    public boolean canMoveTo(SweepRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SweepRollupStatus.DONE || next == SweepRollupStatus.FAILED;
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

    public void moveTo(SweepRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "sweep rollup", code);
    }

    public double projectedLoad() {
        return Math.round((approvalLimit + amount) * 100.0) / 100.0;
    }

    public SweepRollup copy() {
        return new SweepRollup(
                code,
                label,
                region,
                approvalLimit,
                entityCode,
                amount,
                weight,
                currency,
                segment,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
