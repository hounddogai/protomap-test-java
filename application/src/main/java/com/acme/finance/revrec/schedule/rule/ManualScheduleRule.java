package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;

/** One manual schedule rule, with what the planners need to act on it. */
public final class ManualScheduleRule {
    private final String code;
    private String name;
    private final double taxRate;
    private String label;
    private final String unit;
    private int capacity;
    private int tenorDays;
    private double margin;
    private final double discount;
    private final int bookingDate;
    private ManualScheduleRuleStatus status;

    public ManualScheduleRule(
            String code,
            String name,
            double taxRate,
            String label,
            String unit,
            int capacity,
            int tenorDays,
            double margin,
            double discount,
            int bookingDate,
            ManualScheduleRuleStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.label = label;
        this.unit = unit;
        this.capacity = capacity;
        this.tenorDays = tenorDays;
        this.margin = margin;
        this.discount = discount;
        this.bookingDate = bookingDate;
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

    public double getTaxRate() {
        return taxRate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUnit() {
        return unit;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getDiscount() {
        return discount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ManualScheduleRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualScheduleRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualScheduleRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ManualScheduleRuleStatus.PENDING || next == ManualScheduleRuleStatus.CLOSED;
            }
            case PENDING -> {
                return next == ManualScheduleRuleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualScheduleRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual schedule rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((double) capacity * taxRate * 100.0) / 100.0;
    }

    public ManualScheduleRule copy() {
        return new ManualScheduleRule(
                code,
                name,
                taxRate,
                label,
                unit,
                capacity,
                tenorDays,
                margin,
                discount,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
