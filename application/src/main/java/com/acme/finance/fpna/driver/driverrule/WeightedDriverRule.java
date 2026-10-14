package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.text.Text;

/** A weighted driver rule as the driver team keeps it. */
public final class WeightedDriverRule {
    private final String code;
    private String name;
    private double floorValue;
    private String timezone;
    private final int bookingDate;
    private int createdAt;
    private final double amount;
    private final String category;
    private WeightedDriverRuleStatus status;

    public WeightedDriverRule(
            String code,
            String name,
            double floorValue,
            String timezone,
            int bookingDate,
            int createdAt,
            double amount,
            String category,
            WeightedDriverRuleStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.timezone = timezone;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
        this.amount = amount;
        this.category = category;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public WeightedDriverRuleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedDriverRuleStatus status) {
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

    public boolean canMoveTo(WeightedDriverRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedDriverRuleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == WeightedDriverRuleStatus.PUBLISHED || next == WeightedDriverRuleStatus.RETIRED;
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

    public void moveTo(WeightedDriverRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted driver rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round((amount + (double) bookingDate) * 100.0) / 100.0;
    }

    public WeightedDriverRule copy() {
        return new WeightedDriverRule(
                code,
                name,
                floorValue,
                timezone,
                bookingDate,
                createdAt,
                amount,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
