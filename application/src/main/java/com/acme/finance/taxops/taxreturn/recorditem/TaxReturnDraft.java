package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;

/** A tax return draft. Its code is unique within a tenant. */
public final class TaxReturnDraft {
    private String code;
    private String title;
    private final String summary;
    private double amount;
    private String ownerId;
    private final double floorValue;
    private final double interestRate;
    private final double discount;
    private final double budget;
    private final String unit;
    private TaxReturnDraftStatus status;

    public TaxReturnDraft(
            String code,
            String title,
            String summary,
            double amount,
            String ownerId,
            double floorValue,
            double interestRate,
            double discount,
            double budget,
            String unit,
            TaxReturnDraftStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.amount = amount;
        this.ownerId = ownerId;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.discount = discount;
        this.budget = budget;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getBudget() {
        return budget;
    }

    public String getUnit() {
        return unit;
    }

    public TaxReturnDraftStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnDraftStatus status) {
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

    public boolean canMoveTo(TaxReturnDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TaxReturnDraftStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round((amount + budget) * 100.0) / 100.0;
    }

    public TaxReturnDraft copy() {
        return new TaxReturnDraft(
                code,
                title,
                summary,
                amount,
                ownerId,
                floorValue,
                interestRate,
                discount,
                budget,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
