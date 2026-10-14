package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;

/** A variance profile. Its code is unique within a tenant. */
public final class VarianceProfile {
    private String code;
    private final String name;
    private String ownerId;
    private double taxRate;
    private final double cost;
    private final boolean pinned;
    private final String country;
    private final double amount;
    private int bookingDate;
    private VarianceProfileStatus status;

    public VarianceProfile(
            String code,
            String name,
            String ownerId,
            double taxRate,
            double cost,
            boolean pinned,
            String country,
            double amount,
            int bookingDate,
            VarianceProfileStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.taxRate = taxRate;
        this.cost = cost;
        this.pinned = pinned;
        this.country = country;
        this.amount = amount;
        this.bookingDate = bookingDate;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getCost() {
        return cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCountry() {
        return country;
    }

    public double getAmount() {
        return amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public VarianceProfileStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceProfileStatus status) {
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

    public boolean canMoveTo(VarianceProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(VarianceProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((amount - cost) * 100.0) / 100.0;
    }

    public VarianceProfile copy() {
        return new VarianceProfile(code, name, ownerId, taxRate, cost, pinned, country, amount, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
