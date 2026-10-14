package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.text.Text;

/** A global allocation entry as the allocation team keeps it. */
public final class GlobalAllocationEntry {
    private final String code;
    private String name;
    private String source;
    private final double discount;
    private final int attempts;
    private final String phone;
    private double amount;
    private final String country;
    private int durationMinutes;
    private final double minimum;
    private final double ceiling;
    private GlobalAllocationEntryStatus status;

    public GlobalAllocationEntry(
            String code,
            String name,
            String source,
            double discount,
            int attempts,
            String phone,
            double amount,
            String country,
            int durationMinutes,
            double minimum,
            double ceiling,
            GlobalAllocationEntryStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.discount = discount;
        this.attempts = attempts;
        this.phone = phone;
        this.amount = amount;
        this.country = country;
        this.durationMinutes = durationMinutes;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getDiscount() {
        return discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getPhone() {
        return phone;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCountry() {
        return country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public GlobalAllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAllocationEntryStatus status) {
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

    public boolean canMoveTo(GlobalAllocationEntryStatus next) {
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
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == GlobalAllocationEntryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global allocation entry", code);
    }

    public double effectiveTotal() {
        return Math.round((double) durationMinutes * amount * 100.0) / 100.0;
    }

    public GlobalAllocationEntry copy() {
        return new GlobalAllocationEntry(
                code,
                name,
                source,
                discount,
                attempts,
                phone,
                amount,
                country,
                durationMinutes,
                minimum,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
