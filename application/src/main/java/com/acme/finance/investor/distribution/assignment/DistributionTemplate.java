package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;

/** A distribution template. Its code is unique within a tenant. */
public final class DistributionTemplate {
    private final String code;
    private final String label;
    private final double discount;
    private final int graceDays;
    private final boolean pinned;
    private final String summary;
    private final String category;
    private final String ownerId;
    private final String ledgerCode;
    private final double cost;
    private final double interestRate;
    private DistributionTemplateStatus status;

    public DistributionTemplate(
            String code,
            String label,
            double discount,
            int graceDays,
            boolean pinned,
            String summary,
            String category,
            String ownerId,
            String ledgerCode,
            double cost,
            double interestRate,
            DistributionTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.graceDays = graceDays;
        this.pinned = pinned;
        this.summary = summary;
        this.category = category;
        this.ownerId = ownerId;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public String getCategory() {
        return category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public DistributionTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionTemplateStatus status) {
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

    public boolean canMoveTo(DistributionTemplateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DistributionTemplateStatus.WARMING || next == DistributionTemplateStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DistributionTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution template", code);
    }

    public double adjustedTotal() {
        return Math.round(interestRate * cost * 100.0) / 100.0;
    }

    public DistributionTemplate copy() {
        return new DistributionTemplate(
                code,
                label,
                discount,
                graceDays,
                pinned,
                summary,
                category,
                ownerId,
                ledgerCode,
                cost,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
