package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;

/** One regional amortization profile, with what the planners need to act on it. */
public final class RegionalAmortizationProfile {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final String unit;
    private final int sequence;
    private final int quantity;
    private final double approvalLimit;
    private final boolean approved;
    private final double cost;
    private RegionalAmortizationProfileStatus status;

    public RegionalAmortizationProfile(
            String code,
            String name,
            String fiscalPeriod,
            String unit,
            int sequence,
            int quantity,
            double approvalLimit,
            boolean approved,
            double cost,
            RegionalAmortizationProfileStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.unit = unit;
        this.sequence = sequence;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.approved = approved;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getUnit() {
        return unit;
    }

    public int getSequence() {
        return sequence;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getCost() {
        return cost;
    }

    public RegionalAmortizationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAmortizationProfileStatus status) {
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

    public boolean canMoveTo(RegionalAmortizationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(RegionalAmortizationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional amortization profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round(approvalLimit * (double) quantity * 100.0) / 100.0;
    }

    public RegionalAmortizationProfile copy() {
        return new RegionalAmortizationProfile(
                code,
                name,
                fiscalPeriod,
                unit,
                sequence,
                quantity,
                approvalLimit,
                approved,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
