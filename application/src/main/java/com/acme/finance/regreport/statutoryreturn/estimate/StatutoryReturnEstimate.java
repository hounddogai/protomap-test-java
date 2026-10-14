package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;

/** A statutory return estimate as the statutory return team keeps it. */
public final class StatutoryReturnEstimate {
    private final String code;
    private final String name;
    private final String reviewer;
    private final double amount;
    private final double approvalLimit;
    private final double margin;
    private final String ledgerCode;
    private final double discount;
    private final String fiscalPeriod;
    private StatutoryReturnEstimateStatus status;

    public StatutoryReturnEstimate(
            String code,
            String name,
            String reviewer,
            double amount,
            double approvalLimit,
            double margin,
            String ledgerCode,
            double discount,
            String fiscalPeriod,
            StatutoryReturnEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.amount = amount;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public StatutoryReturnEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnEstimateStatus status) {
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

    public boolean canMoveTo(StatutoryReturnEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == StatutoryReturnEstimateStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round(discount * margin * 100.0) / 100.0;
    }

    public StatutoryReturnEstimate copy() {
        return new StatutoryReturnEstimate(
                code,
                name,
                reviewer,
                amount,
                approvalLimit,
                margin,
                ledgerCode,
                discount,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
