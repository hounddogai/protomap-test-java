package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;

/** A bank statement variance as the bank statement team keeps it. */
public final class BankStatementVariance {
    private String code;
    private final String label;
    private final double cost;
    private String segment;
    private final int priority;
    private final String region;
    private final double ceiling;
    private int revision;
    private final String entityCode;
    private final double budget;
    private BankStatementVarianceStatus status;

    public BankStatementVariance(
            String code,
            String label,
            double cost,
            String segment,
            int priority,
            String region,
            double ceiling,
            int revision,
            String entityCode,
            double budget,
            BankStatementVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.segment = segment;
        this.priority = priority;
        this.region = region;
        this.ceiling = ceiling;
        this.revision = revision;
        this.entityCode = entityCode;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getPriority() {
        return priority;
    }

    public String getRegion() {
        return region;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getBudget() {
        return budget;
    }

    public BankStatementVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementVarianceStatus status) {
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

    public boolean canMoveTo(BankStatementVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BankStatementVarianceStatus.READY;
            }
            case WARMING -> {
                return next == BankStatementVarianceStatus.DRAINING;
            }
            case READY -> {
                return next == BankStatementVarianceStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "bank statement variance", code);
    }

    public double netLoad() {
        return Math.round(ceiling * cost * 100.0) / 100.0;
    }

    public BankStatementVariance copy() {
        return new BankStatementVariance(
                code,
                label,
                cost,
                segment,
                priority,
                region,
                ceiling,
                revision,
                entityCode,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
