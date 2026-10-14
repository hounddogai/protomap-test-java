package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a legacy scenario schedule and its current status. */
public final class LegacyScenarioSchedule {
    private final String code;
    private final String title;
    private final String phone;
    private final double amount;
    private int updatedAt;
    private final int retries;
    private final double budget;
    private final String category;
    private final double discount;
    private final String contactEmail;
    private LegacyScenarioScheduleStatus status;

    public LegacyScenarioSchedule(
            String code,
            String title,
            String phone,
            double amount,
            int updatedAt,
            int retries,
            double budget,
            String category,
            double discount,
            String contactEmail,
            LegacyScenarioScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.amount = amount;
        this.updatedAt = updatedAt;
        this.retries = retries;
        this.budget = budget;
        this.category = category;
        this.discount = discount;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public double getAmount() {
        return amount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRetries() {
        return retries;
    }

    public double getBudget() {
        return budget;
    }

    public String getCategory() {
        return category;
    }

    public double getDiscount() {
        return discount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public LegacyScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScenarioScheduleStatus status) {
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

    public boolean canMoveTo(LegacyScenarioScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyScenarioScheduleStatus.CLOSED;
            }
            case PENDING -> {
                return next == LegacyScenarioScheduleStatus.ACTIVE || next == LegacyScenarioScheduleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(LegacyScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy scenario schedule", code);
    }

    public double weightedVolume() {
        return Math.round((amount - budget) * 100.0) / 100.0;
    }

    public LegacyScenarioSchedule copy() {
        return new LegacyScenarioSchedule(
                code,
                title,
                phone,
                amount,
                updatedAt,
                retries,
                budget,
                category,
                discount,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
