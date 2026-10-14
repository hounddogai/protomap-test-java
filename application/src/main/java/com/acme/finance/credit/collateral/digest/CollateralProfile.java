package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;

/** A collateral profile as the collateral team keeps it. */
public final class CollateralProfile {
    private final String code;
    private final String label;
    private String source;
    private final int quantity;
    private String name;
    private double interestRate;
    private final int bookingDate;
    private double minimum;
    private final double ceiling;
    private final double budget;
    private final boolean active;
    private CollateralProfileStatus status;

    public CollateralProfile(
            String code,
            String label,
            String source,
            int quantity,
            String name,
            double interestRate,
            int bookingDate,
            double minimum,
            double ceiling,
            double budget,
            boolean active,
            CollateralProfileStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.quantity = quantity;
        this.name = name;
        this.interestRate = interestRate;
        this.bookingDate = bookingDate;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.budget = budget;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isActive() {
        return active;
    }

    public CollateralProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralProfileStatus status) {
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

    public boolean canMoveTo(CollateralProfileStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CollateralProfileStatus.PUBLISHED || next == CollateralProfileStatus.RETIRED;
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

    public void moveTo(CollateralProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((budget - minimum) * 100.0) / 100.0;
    }

    public CollateralProfile copy() {
        return new CollateralProfile(
                code,
                label,
                source,
                quantity,
                name,
                interestRate,
                bookingDate,
                minimum,
                ceiling,
                budget,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
