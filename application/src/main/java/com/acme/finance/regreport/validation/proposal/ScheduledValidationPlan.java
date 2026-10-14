package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled validation plan and its current status. */
public final class ScheduledValidationPlan {
    private String code;
    private final String name;
    private int startsAt;
    private String category;
    private int durationMinutes;
    private final String unit;
    private final String country;
    private final int quantity;
    private final int createdAt;
    private ScheduledValidationPlanStatus status;

    public ScheduledValidationPlan(
            String code,
            String name,
            int startsAt,
            String category,
            int durationMinutes,
            String unit,
            String country,
            int quantity,
            int createdAt,
            ScheduledValidationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.country = country;
        this.quantity = quantity;
        this.createdAt = createdAt;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public ScheduledValidationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledValidationPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledValidationPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledValidationPlanStatus.APPROVED || next == ScheduledValidationPlanStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ScheduledValidationPlanStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledValidationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled validation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled validation plan", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) quantity - (double) startsAt) * 100.0) / 100.0;
    }

    public ScheduledValidationPlan copy() {
        return new ScheduledValidationPlan(
                code,
                name,
                startsAt,
                category,
                durationMinutes,
                unit,
                country,
                quantity,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
